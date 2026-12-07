import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int ticks = input.nextInt();
        int perTurn = input.nextInt();
        System.out.println(wholeTurns(ticks, perTurn) + " " + ticksToNextTurn(ticks, perTurn));
    }

    static int wholeTurns(int ticks, int perTurn) {
        return ticks / perTurn;
    }

    static int ticksToNextTurn(int ticks, int perTurn) {
        return ticks % perTurn == 0 ? 0 : perTurn - ticks % perTurn;
    }
}
