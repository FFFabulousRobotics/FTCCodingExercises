package ftcsim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.firstinspires.ftc.robotcore.external.Telemetry;

final class SimTelemetry implements Telemetry {
    private final List<Entry> entries = new ArrayList<>();

    @Override
    public Item addData(String caption, Object value) {
        Entry entry = new Entry(caption, value);
        entries.add(entry);
        return entry;
    }

    @Override
    public Item addData(String caption, String format, Object... args) {
        return addData(caption, String.format(Locale.ROOT, format, args));
    }

    @Override
    public boolean update() {
        if (entries.isEmpty()) {
            return false;
        }
        for (Entry entry : entries) {
            System.out.println(entry.caption + ": " + entry.value);
        }
        entries.clear();
        return true;
    }

    private static final class Entry implements Item {
        private String caption;
        private Object value;

        private Entry(String caption, Object value) {
            this.caption = caption;
            this.value = value;
        }

        @Override
        public String getCaption() {
            return caption;
        }

        @Override
        public Item setCaption(String caption) {
            this.caption = caption;
            return this;
        }

        @Override
        public Item setValue(Object value) {
            this.value = value;
            return this;
        }

        @Override
        public Item setValue(String format, Object... args) {
            return setValue(String.format(Locale.ROOT, format, args));
        }
    }
}
