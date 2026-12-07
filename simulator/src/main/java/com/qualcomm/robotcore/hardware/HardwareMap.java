package com.qualcomm.robotcore.hardware;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public class HardwareMap implements Iterable<HardwareDevice> {
    private final Map<String, List<HardwareDevice>> devices = new LinkedHashMap<>();

    public DeviceMapping<DcMotor> dcMotor = new DeviceMapping<>(DcMotor.class);
    public DeviceMapping<Servo> servo = new DeviceMapping<>(Servo.class);
    public DeviceMapping<DigitalChannel> digitalChannel = new DeviceMapping<>(DigitalChannel.class);

    public <T> T get(Class<? extends T> classOrInterface, String deviceName) {
        T device = tryGet(classOrInterface, deviceName);
        if (device == null) {
            throw new IllegalArgumentException(
                    "No " + classOrInterface.getSimpleName() + " named " + deviceName);
        }
        return device;
    }

    public <T> T tryGet(Class<? extends T> classOrInterface, String deviceName) {
        for (HardwareDevice device : devices.getOrDefault(deviceName.trim(), List.of())) {
            if (classOrInterface.isInstance(device)) {
                return classOrInterface.cast(device);
            }
        }
        return null;
    }

    public HardwareDevice get(String deviceName) {
        return get(HardwareDevice.class, deviceName);
    }

    public <T> List<T> getAll(Class<? extends T> classOrInterface) {
        List<T> matches = new ArrayList<>();
        for (HardwareDevice device : this) {
            if (classOrInterface.isInstance(device)) {
                matches.add(classOrInterface.cast(device));
            }
        }
        return matches;
    }

    public void put(String deviceName, HardwareDevice device) {
        devices.computeIfAbsent(deviceName.trim(), name -> new ArrayList<>()).add(device);
    }

    public int size() {
        return allDevices().size();
    }

    @Override
    public Iterator<HardwareDevice> iterator() {
        return allDevices().iterator();
    }

    private LinkedHashSet<HardwareDevice> allDevices() {
        LinkedHashSet<HardwareDevice> all = new LinkedHashSet<>();
        for (List<HardwareDevice> namedDevices : devices.values()) {
            all.addAll(namedDevices);
        }
        return all;
    }

    public class DeviceMapping<DEVICE_TYPE extends HardwareDevice> implements Iterable<DEVICE_TYPE> {
        private final Class<DEVICE_TYPE> type;

        public DeviceMapping(Class<DEVICE_TYPE> type) {
            this.type = type;
        }

        public DEVICE_TYPE get(String deviceName) {
            return HardwareMap.this.get(type, deviceName);
        }

        public boolean contains(String deviceName) {
            return tryGet(type, deviceName) != null;
        }

        public int size() {
            return getAll(type).size();
        }

        @Override
        public Iterator<DEVICE_TYPE> iterator() {
            return getAll(type).iterator();
        }
    }
}
