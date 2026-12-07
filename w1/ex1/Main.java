import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int ticks = input.nextInt();
        int perTurn = input.nextInt();
        System.out.println(wholeTurns(ticks, perTurn) + " " + ticksToNextTurn(ticks, perTurn));
    }

    static int wholeTurns(int ticks, int perTurn) {
        throw new UnsupportedOperationException("TODO: wholeTurns");
    }

    static int ticksToNextTurn(int ticks, int perTurn) {
        throw new UnsupportedOperationException("TODO: ticksToNextTurn");
    }
}
