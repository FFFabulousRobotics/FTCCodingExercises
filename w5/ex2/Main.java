import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BooleanSupplier;

interface AutoStep {
    boolean run();
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        AutoStep[] steps = new AutoStep[input.nextInt()];
        int stopAfter = input.nextInt();
        List<String> trace = new ArrayList<>();
        for (int i = 0; i < steps.length; i++) {
            String actionName = input.next();
            boolean succeeds = input.nextBoolean();
            steps[i] = () -> {
                trace.add(actionName);
                return succeeds;
            };
        }
        BooleanSupplier active = () -> stopAfter < 0 || trace.size() < stopAfter;
        String result = runRoute(steps, active);
        System.out.println(trace.isEmpty() ? "NONE" : String.join(" ", trace));
        System.out.println(result);
    }

    static String runRoute(AutoStep[] steps, BooleanSupplier active) {
        throw new UnsupportedOperationException("TODO: runRoute");
    }
}
