package ftcsim;

import com.qualcomm.robotcore.hardware.DigitalChannel;
import java.util.Objects;

final class SimDigitalChannel implements DigitalChannel {
    private Mode mode = Mode.INPUT;
    private boolean inputState;
    private boolean outputState;

    @Override
    public Mode getMode() {
        return mode;
    }

    @Override
    public void setMode(Mode mode) {
        this.mode = Objects.requireNonNull(mode);
    }

    @Override
    public boolean getState() {
        return mode == Mode.INPUT ? inputState : outputState;
    }

    @Override
    public void setState(boolean state) {
        if (mode == Mode.OUTPUT) {
            outputState = state;
        }
    }

    void setInputState(boolean state) {
        inputState = state;
    }
}
