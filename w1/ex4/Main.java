import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        double power = drivePower(input.nextFloat(), input.nextBoolean());
        System.out.printf(Locale.ROOT, "%.6f%n", power == 0.0 ? 0.0 : power);
    }

    static double drivePower(float stickY, boolean slow) {
        throw new UnsupportedOperationException("TODO: drivePower");
    }
}
