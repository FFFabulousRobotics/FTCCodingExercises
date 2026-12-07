package com.qualcomm.robotcore.eventloop.opmode;

/** Access to OpMode lifecycle state for the desktop driver. */
public final class SimulationAccess {
    private static final ThreadLocal<OpMode> ACTIVE_OP_MODE = new ThreadLocal<>();

    private SimulationAccess() {
    }

    public static boolean hasStopRequest(OpMode opMode) {
        return opMode.hasStopRequest();
    }

    public static void initializeClock(OpMode opMode) {
        opMode.simulationEpochNanos = System.nanoTime();
    }

    public static long nanoTime() {
        OpMode active = ACTIVE_OP_MODE.get();
        if (active == null) {
            return System.nanoTime();
        }
        return active.simulationEpochNanos + Math.round(active.time * 1_000_000_000);
    }

    public static void runWithClock(OpMode opMode, Runnable callback) {
        OpMode previous = ACTIVE_OP_MODE.get();
        ACTIVE_OP_MODE.set(opMode);
        try {
            callback.run();
        } finally {
            if (previous == null) {
                ACTIVE_OP_MODE.remove();
            } else {
                ACTIVE_OP_MODE.set(previous);
            }
        }
    }
}
