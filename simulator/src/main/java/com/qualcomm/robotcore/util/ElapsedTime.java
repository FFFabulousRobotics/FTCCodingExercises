package com.qualcomm.robotcore.util;

import com.qualcomm.robotcore.eventloop.opmode.SimulationAccess;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class ElapsedTime {
    public static final long SECOND_IN_NANO = 1_000_000_000;
    public static final long MILLIS_IN_NANO = 1_000_000;

    public enum Resolution {
        SECONDS, MILLISECONDS
    }

    protected volatile long nsStartTime;
    protected final double resolution;

    public ElapsedTime() {
        this(Resolution.SECONDS);
    }

    public ElapsedTime(long startTime) {
        resolution = SECOND_IN_NANO;
        nsStartTime = startTime;
    }

    public ElapsedTime(Resolution resolution) {
        this.resolution = switch (resolution) {
            case SECONDS -> SECOND_IN_NANO;
            case MILLISECONDS -> MILLIS_IN_NANO;
        };
        nsStartTime = SimulationAccess.nanoTime();
    }

    protected long nsNow() {
        return SimulationAccess.nanoTime();
    }

    public void reset() {
        nsStartTime = nsNow();
    }

    public long now(TimeUnit unit) {
        return unit.convert(nsNow(), TimeUnit.NANOSECONDS);
    }

    public double startTime() {
        return nsStartTime / resolution;
    }

    public long startTimeNanoseconds() {
        return nsStartTime;
    }

    public double time() {
        return nanoseconds() / resolution;
    }

    public long time(TimeUnit unit) {
        return unit.convert(nanoseconds(), TimeUnit.NANOSECONDS);
    }

    public double seconds() {
        return (double) nanoseconds() / SECOND_IN_NANO;
    }

    public double milliseconds() {
        return (double) nanoseconds() / MILLIS_IN_NANO;
    }

    public long nanoseconds() {
        return nsNow() - nsStartTime;
    }

    public Resolution getResolution() {
        return resolution == SECOND_IN_NANO ? Resolution.SECONDS : Resolution.MILLISECONDS;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%.4f %s", time(),
                getResolution().name().toLowerCase(Locale.ROOT));
    }
}
