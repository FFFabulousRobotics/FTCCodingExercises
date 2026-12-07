package ftcsim;

import com.qualcomm.robotcore.hardware.Servo;
import java.util.Objects;

final class SimServo implements Servo {
    private Direction direction = Direction.FORWARD;
    private double physicalPosition;
    private double min = MIN_POSITION;
    private double max = MAX_POSITION;

    @Override
    public void setDirection(Direction direction) {
        this.direction = Objects.requireNonNull(direction);
    }

    @Override
    public Direction getDirection() {
        return direction;
    }

    @Override
    public void setPosition(double position) {
        if (!Double.isFinite(position)) {
            throw new IllegalArgumentException("Servo position must be finite.");
        }
        position = Math.clamp(position, MIN_POSITION, MAX_POSITION);
        physicalPosition = min + applyDirection(position) * (max - min);
    }

    @Override
    public double getPosition() {
        double position = Math.clamp((physicalPosition - min) / (max - min), MIN_POSITION, MAX_POSITION);
        return applyDirection(position);
    }

    @Override
    public void scaleRange(double min, double max) {
        min = Math.clamp(min, MIN_POSITION, MAX_POSITION);
        max = Math.clamp(max, MIN_POSITION, MAX_POSITION);
        if (!(min < max)) {
            throw new IllegalArgumentException("Servo range must be increasing.");
        }
        this.min = min;
        this.max = max;
    }

    private double applyDirection(double position) {
        return direction == Direction.FORWARD ? position : 1.0 - position;
    }
}
