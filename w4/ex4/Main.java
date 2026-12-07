import java.util.Locale;
import java.util.Scanner;

enum MoveStatus {
    CANCELLED, DONE, TIMEOUT, MOVING
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        System.out.println(moveStatus(input.nextBoolean(), input.nextBoolean(),
                input.nextDouble(), input.nextDouble()));
    }

    static MoveStatus moveStatus(boolean cancel, boolean busy, double elapsedSeconds,
                                 double timeoutSeconds) {
        throw new UnsupportedOperationException("TODO: moveStatus");
    }
}
