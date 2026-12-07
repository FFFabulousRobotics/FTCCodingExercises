import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        double[] powers = mix(input.nextDouble(), input.nextDouble());
        double left = powers[0] == 0.0 ? 0.0 : powers[0];
        double right = powers[1] == 0.0 ? 0.0 : powers[1];
        System.out.printf(Locale.ROOT, "%.3f %.3f%n", left, right);
    }

    static double[] mix(double forward, double turn) {
        throw new UnsupportedOperationException("TODO: mix");
    }
}
