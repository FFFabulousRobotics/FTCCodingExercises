package org.firstinspires.ftc.robotcore.external.navigation;

public enum CurrentUnit {
    AMPS(1.0),
    MILLIAMPS(0.001);

    private final double ampsPerUnit;

    CurrentUnit(double ampsPerUnit) {
        this.ampsPerUnit = ampsPerUnit;
    }

    public double toAmps(double value) {
        return AMPS.convert(value, this);
    }

    public double toMilliAmps(double value) {
        return MILLIAMPS.convert(value, this);
    }

    public double convert(double value, CurrentUnit from) {
        return from == this ? value : value * from.ampsPerUnit / ampsPerUnit;
    }
}
