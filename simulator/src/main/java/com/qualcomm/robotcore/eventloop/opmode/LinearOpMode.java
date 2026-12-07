package com.qualcomm.robotcore.eventloop.opmode;

import java.util.concurrent.TimeUnit;

/** Runs student code between driver-controlled checkpoints on the desktop. */
public abstract class LinearOpMode extends OpMode {
    private static final long CHECKPOINT_TIMEOUT_NANOS = TimeUnit.SECONDS.toNanos(2);

    private enum Phase {
        RUNNING, WAITING_FOR_START, IDLE, FINISHED
    }

    private final Object lifecycle = new Object();
    private volatile boolean started;
    private Phase phase = Phase.RUNNING;
    private Thread worker;
    private Throwable failure;
    private boolean checkpointFailed;

    public abstract void runOpMode() throws InterruptedException;

    public void waitForStart() {
        if (!isStarted()) {
            pause(Phase.WAITING_FOR_START);
        }
    }

    public final void idle() {
        pause(Phase.IDLE);
    }

    public final void sleep(long milliseconds) {
        long startMillis = Math.round(time * 1000);
        while (!isStopRequested() && Math.round(time * 1000) - startMillis < milliseconds) {
            idle();
        }
    }

    public final boolean opModeIsActive() {
        if (isStarted() && !isStopRequested()) {
            idle();
        }
        return isStarted() && !isStopRequested();
    }

    public final boolean opModeInInit() {
        if (!isStarted() && !isStopRequested()) {
            idle();
        }
        return !isStarted() && !isStopRequested();
    }

    public final boolean isStarted() {
        return started || Thread.currentThread().isInterrupted();
    }

    public final boolean isStopRequested() {
        return hasStopRequest() || Thread.currentThread().isInterrupted();
    }

    @Override
    public final void init() {
        synchronized (lifecycle) {
            if (worker != null) {
                throw new IllegalStateException("This OpMode has already been initialized.");
            }
            worker = Thread.ofVirtual().name("FTC LinearOpMode")
                    .start(() -> SimulationAccess.runWithClock(this, this::execute));
            awaitCheckpoint();
        }
    }

    @Override
    public final void init_loop() {
        loop();
    }

    @Override
    public final void start() {
        synchronized (lifecycle) {
            started = true;
            if (phase == Phase.WAITING_FOR_START || phase == Phase.IDLE) {
                resumeWorker();
            }
        }
    }

    @Override
    public final void loop() {
        synchronized (lifecycle) {
            if (phase == Phase.IDLE) {
                resumeWorker();
            }
        }
    }

    @Override
    public final void stop() {
        synchronized (lifecycle) {
            requestOpModeStop();
            if (worker != null && phase != Phase.FINISHED) {
                phase = Phase.RUNNING;
                worker.interrupt();
                lifecycle.notifyAll();
                if (!checkpointFailed) {
                    awaitCheckpoint();
                }
            }
        }
    }

    private void pause(Phase checkpoint) {
        synchronized (lifecycle) {
            if (isStopRequested()) {
                return;
            }
            phase = checkpoint;
            lifecycle.notifyAll();
            while (phase == checkpoint && !isStopRequested()) {
                try {
                    lifecycle.wait();
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private void execute() {
        try {
            runOpMode();
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        } catch (RuntimeException | Error problem) {
            failure = problem;
        } finally {
            synchronized (lifecycle) {
                requestOpModeStop();
                phase = Phase.FINISHED;
                lifecycle.notifyAll();
            }
        }
    }

    private void resumeWorker() {
        phase = Phase.RUNNING;
        lifecycle.notifyAll();
        awaitCheckpoint();
    }

    private void awaitCheckpoint() {
        long deadline = System.nanoTime() + CHECKPOINT_TIMEOUT_NANOS;
        while (phase == Phase.RUNNING) {
            long remaining = deadline - System.nanoTime();
            if (remaining <= 0) {
                checkpointFailed = true;
                requestOpModeStop();
                worker.interrupt();
                throw new IllegalStateException("LinearOpMode did not reach a simulation checkpoint.");
            }
            try {
                TimeUnit.NANOSECONDS.timedWait(lifecycle, remaining);
            } catch (InterruptedException interrupted) {
                checkpointFailed = true;
                requestOpModeStop();
                worker.interrupt();
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for LinearOpMode.", interrupted);
            }
        }
        if (failure instanceof RuntimeException problem) {
            throw problem;
        }
        if (failure instanceof Error problem) {
            throw problem;
        }
    }
}
