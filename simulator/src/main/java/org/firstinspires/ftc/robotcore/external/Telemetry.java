package org.firstinspires.ftc.robotcore.external;

public interface Telemetry {
    Item addData(String caption, Object value);

    Item addData(String caption, String format, Object... args);

    boolean update();

    interface Item {
        String getCaption();

        Item setCaption(String caption);

        Item setValue(Object value);

        Item setValue(String format, Object... args);
    }
}
