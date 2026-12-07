import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

enum LiftPreset {
    HOME, MID, HIGH
}

class LiftTarget {
    private int maxTicks;
    private int ticks;

    LiftTarget(int maxTicks) {
        throw new UnsupportedOperationException("TODO: LiftTarget");
    }

    void setTicks(int requested) {
        throw new UnsupportedOperationException("TODO: setTicks");
    }

    void selectPreset(LiftPreset preset) {
        throw new UnsupportedOperationException("TODO: selectPreset");
    }

    int getTicks() {
        throw new UnsupportedOperationException("TODO: getTicks");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, LiftTarget> targets = new HashMap<>();
        int commands = input.nextInt();
        for (int i = 0; i < commands; i++) {
            String command = input.next();
            String id = input.next();
            switch (command) {
                case "NEW" -> targets.put(id, new LiftTarget(input.nextInt()));
                case "SET" -> targets.get(id).setTicks(input.nextInt());
                case "PRESET" -> targets.get(id).selectPreset(LiftPreset.valueOf(input.next()));
                case "GET" -> System.out.println(targets.get(id).getTicks());
                default -> throw new IllegalArgumentException(command);
            }
        }
    }
}
