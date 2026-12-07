package com.qualcomm.robotcore.eventloop.opmode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

/** FTC OpMode callbacks and fields supported by the desktop simulator. */
public abstract class OpMode {
    public volatile Gamepad gamepad1;
    public volatile Gamepad gamepad2;
    public volatile HardwareMap hardwareMap;
    public Telemetry telemetry;
    public volatile double time;

    long simulationEpochNanos = System.nanoTime();
    private volatile double runtimeOrigin;
    private volatile boolean stopRequested;

    public abstract void init();

    public void init_loop() {
    }

    public void start() {
    }

    public abstract void loop();

    public void stop() {
    }

    public double getRuntime() {
        return time - runtimeOrigin;
    }

    public void resetRuntime() {
        runtimeOrigin = time;
    }

    public final void requestOpModeStop() {
        stopRequested = true;
    }

    final boolean hasStopRequest() {
        return stopRequested;
    }
}
