import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] aTrials = readTrials(input);
        String[] bTrials = readTrials(input);
        int a = countPass(aTrials);
        int b = countPass(bTrials);
        System.out.println(a + " " + b);
        System.out.println(chooseRoute(a, b));
    }

    private static String[] readTrials(Scanner input) {
        String[] trials = new String[3];
        for (int i = 0; i < trials.length; i++) {
            trials[i] = input.next();
        }
        return trials;
    }

    static int countPass(String[] trials) {
        throw new UnsupportedOperationException("TODO: countPass");
    }

    static String chooseRoute(int a, int b) {
        throw new UnsupportedOperationException("TODO: chooseRoute");
    }
}
