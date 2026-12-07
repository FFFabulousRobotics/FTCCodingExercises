package ftcsim;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.SimulationAccess;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Configures simulated hardware and advances an OpMode from a desktop driver. */
public final class SimRobot {
    private static final int MILLIS_PER_STEP = 20;

    private enum Stage {
        NEW, INITIALIZED, RUNNING, STOPPED
    }

    private final OpMode opMode;
    private final HardwareMap hardwareMap = new HardwareMap();
    private final List<SimMotor> motors = new ArrayList<>();
    private Stage stage = Stage.NEW;
    private long elapsedMillis;

    public SimRobot(OpMode opMode) {
        this(opMode, true);
    }

    public SimRobot(OpMode opMode, boolean includeDefaultDevices) {
        this.opMode = Objects.requireNonNull(opMode);
        opMode.gamepad1 = new Gamepad();
        opMode.gamepad2 = new Gamepad();
        opMode.hardwareMap = hardwareMap;
        opMode.telemetry = new SimTelemetry();
        SimulationAccess.initializeClock(opMode);
        if (includeDefaultDevices) {
            addMotor("intake");
            addMotor("lift");
            addDigitalChannel("beamBreak");
            setBeamBlocked(false);
        }
    }

    public DcMotorEx addMotor(String name) {
        SimMotor motor = new SimMotor();
        register(name, motor);
        motors.add(motor);
        return motor;
    }

    public Servo addServo(String name) {
        SimServo servo = new SimServo();
        register(name, servo);
        return servo;
    }

    public DigitalChannel addDigitalChannel(String name) {
        SimDigitalChannel channel = new SimDigitalChannel();
        register(name, channel);
        return channel;
    }

    public void setMotorCurrentMilliamps(String name, double currentMilliamps) {
        hardwareMap.get(SimMotor.class, name).setCurrentMilliamps(currentMilliamps);
    }

    public void setDigitalInput(String name, boolean high) {
        hardwareMap.get(SimDigitalChannel.class, name).setInputState(high);
    }

    public void setBeamBlocked(boolean blocked) {
        setDigitalInput("beamBreak", !blocked);
    }

    public void init() {
        requireStage(Stage.NEW);
        stage = Stage.INITIALIZED;
        invoke(opMode::init);
    }

    public void initLoop() {
        requireStage(Stage.INITIALIZED);
        tick(opMode::init_loop);
    }

    public void start() {
        requireStage(Stage.INITIALIZED);
        stage = Stage.RUNNING;
        opMode.resetRuntime();
        invoke(opMode::start);
    }

    public void step() {
        if (stage == Stage.STOPPED) {
            return;
        }
        // Also accept callers that invoked the OpMode lifecycle directly.
        if (stage == Stage.NEW
                && (!(opMode instanceof LinearOpMode linear) || linear.isStarted())) {
            stage = Stage.RUNNING;
        }
        requireStage(Stage.RUNNING);
        tick(opMode::loop);
    }

    public void stop() {
        Stage previousStage = stage;
        stage = Stage.STOPPED;
        try {
            if (previousStage == Stage.INITIALIZED || previousStage == Stage.RUNNING) {
                SimulationAccess.runWithClock(opMode, opMode::stop);
            }
        } finally {
            for (SimMotor motor : motors) {
                motor.setPower(0);
            }
        }
    }

    private void register(String name, HardwareDevice device) {
        requireStage(Stage.NEW);
        if (name.isBlank() || hardwareMap.tryGet(HardwareDevice.class, name) != null) {
            throw new IllegalArgumentException("Expected a new, nonempty hardware name: " + name);
        }
        hardwareMap.put(name, device);
    }

    private void requireStage(Stage expected) {
        if (stage != expected) {
            throw new IllegalStateException("Expected simulator stage " + expected + ", found " + stage);
        }
    }

    private void tick(Runnable callback) {
        invoke(callback);
        if (stage != Stage.STOPPED) {
            for (SimMotor motor : motors) {
                motor.advance();
            }
            elapsedMillis += MILLIS_PER_STEP;
            opMode.time = elapsedMillis / 1000.0;
        }
    }

    private void invoke(Runnable callback) {
        try {
            if (!SimulationAccess.hasStopRequest(opMode)) {
                SimulationAccess.runWithClock(opMode, callback);
            }
            if (SimulationAccess.hasStopRequest(opMode)) {
                stop();
            }
        } catch (RuntimeException | Error problem) {
            if (stage != Stage.STOPPED) {
                try {
                    stop();
                } catch (RuntimeException | Error cleanupProblem) {
                    if (problem != cleanupProblem) {
                        problem.addSuppressed(cleanupProblem);
                    }
                }
            }
            throw problem;
        }
    }
}
