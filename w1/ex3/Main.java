import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] milliamps = new int[input.nextInt()];
        int threshold = input.nextInt();
        for (int i = 0; i < milliamps.length; i++) {
            milliamps[i] = input.nextInt();
        }
        System.out.println(countAbove(milliamps, threshold));
    }

    static int countAbove(int[] milliamps, int threshold) {
        throw new UnsupportedOperationException("TODO: countAbove");
    }
}
