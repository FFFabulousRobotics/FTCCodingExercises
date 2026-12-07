import java.util.Scanner;

class RouteTrial {
    private String name;
    private int successes;

    RouteTrial(String name, int successes) {
        throw new UnsupportedOperationException("TODO: RouteTrial");
    }

    String getName() {
        throw new UnsupportedOperationException("TODO: getName");
    }

    int getSuccesses() {
        throw new UnsupportedOperationException("TODO: getSuccesses");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RouteTrial[] trials = new RouteTrial[input.nextInt()];
        for (int i = 0; i < trials.length; i++) {
            trials[i] = new RouteTrial(input.next(), input.nextInt());
        }
        System.out.println(bestRoute(trials).getName());
    }

    static RouteTrial bestRoute(RouteTrial[] trials) {
        throw new UnsupportedOperationException("TODO: bestRoute");
    }
}
