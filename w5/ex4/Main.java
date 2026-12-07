import java.util.Scanner;

enum Phase {
    IDLE, AUTONOMOUS, READY, TELEOP, STOPPED
}

class RunSequence {
    private Phase phase = Phase.IDLE;

    Phase accept(String event) {
        throw new UnsupportedOperationException("TODO: accept");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int events = input.nextInt();
        RunSequence sequence = new RunSequence();
        for (int i = 0; i < events; i++) {
            System.out.println(sequence.accept(input.next()));
        }
    }
}
