package com.qualcomm.robotcore.hardware;

public interface DcMotor extends DcMotorSimple {
    enum RunMode {
        RUN_WITHOUT_ENCODER,
        RUN_USING_ENCODER,
        RUN_TO_POSITION,
        STOP_AND_RESET_ENCODER,
        @Deprecated RUN_WITHOUT_ENCODERS,
        @Deprecated RUN_USING_ENCODERS,
        @Deprecated RESET_ENCODERS;

        public RunMode migrate() {
            return switch (this) {
                case RUN_WITHOUT_ENCODERS -> RUN_WITHOUT_ENCODER;
                case RUN_USING_ENCODERS -> RUN_USING_ENCODER;
                case RESET_ENCODERS -> STOP_AND_RESET_ENCODER;
                default -> this;
            };
        }

        public boolean isPIDMode() {
            return migrate() == RUN_USING_ENCODER || this == RUN_TO_POSITION;
        }
    }

    enum ZeroPowerBehavior {
        UNKNOWN, BRAKE, FLOAT
    }

    void setMode(RunMode mode);

    RunMode getMode();

    void setZeroPowerBehavior(ZeroPowerBehavior behavior);

    ZeroPowerBehavior getZeroPowerBehavior();

    void setTargetPosition(int position);

    int getTargetPosition();

    int getCurrentPosition();

    boolean isBusy();
}
