import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(intakeCommand(input.nextBoolean(), input.nextBoolean(),
                input.nextBoolean(), input.nextBoolean()));
    }

    static int intakeCommand(boolean enabled, boolean collect, boolean eject, boolean blocked) {
        throw new UnsupportedOperationException("TODO: intakeCommand");
    }
}
