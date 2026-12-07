package ftcsim;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import java.util.Objects;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

final class SimMotor implements DcMotorEx {
    private static final int TICKS_PER_STEP_AT_FULL_POWER = 100;

    private Direction direction = Direction.FORWARD;
    private RunMode mode = RunMode.RUN_WITHOUT_ENCODER;
    private ZeroPowerBehavior zeroPowerBehavior = ZeroPowerBehavior.FLOAT;
    private double shaftTicks;
    private double power;
    private double currentMilliamps;
    private int targetPosition;

    @Override
    public void setDirection(Direction direction) {
        this.direction = Objects.requireNonNull(direction);
    }

    @Override
    public Direction getDirection() {
        return direction;
    }

    @Override
    public void setPower(double power) {
        if (!Double.isFinite(power)) {
            throw new IllegalArgumentException("Motor power must be finite.");
        }
        this.power = Math.clamp(power, -1.0, 1.0);
    }

    @Override
    public double getPower() {
        return power;
    }

    @Override
    public void setMode(RunMode mode) {
        this.mode = mode.migrate();
        if (this.mode == RunMode.STOP_AND_RESET_ENCODER) {
            shaftTicks = 0;
            power = 0;
        }
    }

    @Override
    public RunMode getMode() {
        return mode;
    }

    @Override
    public void setZeroPowerBehavior(ZeroPowerBehavior behavior) {
        if (Objects.requireNonNull(behavior) == ZeroPowerBehavior.UNKNOWN) {
            throw new IllegalArgumentException("Set zero-power behavior to BRAKE or FLOAT.");
        }
        zeroPowerBehavior = behavior;
    }

    @Override
    public ZeroPowerBehavior getZeroPowerBehavior() {
        return zeroPowerBehavior;
    }

    @Override
    public void setTargetPosition(int position) {
        targetPosition = position;
    }

    @Override
    public int getTargetPosition() {
        return targetPosition;
    }

    @Override
    public int getCurrentPosition() {
        return (int) Math.round(shaftTicks * directionSign());
    }

    @Override
    public boolean isBusy() {
        return mode == RunMode.RUN_TO_POSITION && getCurrentPosition() != targetPosition;
    }

    @Override
    public double getCurrent(CurrentUnit unit) {
        return unit.convert(currentMilliamps, CurrentUnit.MILLIAMPS);
    }

    void setCurrentMilliamps(double currentMilliamps) {
        if (!Double.isFinite(currentMilliamps) || currentMilliamps < 0) {
            throw new IllegalArgumentException("Current must be finite and nonnegative.");
        }
        this.currentMilliamps = currentMilliamps;
    }

    void advance() {
        double delta = power * TICKS_PER_STEP_AT_FULL_POWER;
        switch (mode) {
            case RUN_TO_POSITION -> {
                double remaining = (double) targetPosition * directionSign() - shaftTicks;
                double distance = Math.min(Math.abs(remaining), Math.abs(delta));
                shaftTicks += Math.copySign(distance, remaining);
            }
            case RUN_USING_ENCODER, RUN_WITHOUT_ENCODER -> shaftTicks += delta * directionSign();
            default -> { }
        }
    }

    private int directionSign() {
        return direction == Direction.FORWARD ? 1 : -1;
    }
}
