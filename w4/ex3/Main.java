import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;
import ftcsim.SimRobot;
import java.util.Locale;
import java.util.Scanner;

class ClawToggle {
    private boolean previousPressed;
    private boolean open;

    ClawToggle(boolean initiallyPressed) {
        throw new UnsupportedOperationException("TODO: ClawToggle");
    }

    boolean updateClaw(boolean pressed) {
        throw new UnsupportedOperationException("TODO: updateClaw");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean initiallyPressed = input.nextBoolean();
        int frames = input.nextInt();
        OpMode opMode = new OpMode() {
            @Override public void init() {}
            @Override public void loop() {}
        };
        SimRobot robot = new SimRobot(opMode, false);
        Servo claw = robot.addServo("claw");
        claw.setPosition(0.25);
        ClawToggle toggle = new ClawToggle(initiallyPressed);
        for (int i = 0; i < frames; i++) {
            claw.setPosition(toggle.updateClaw(input.nextBoolean()) ? 0.65 : 0.25);
            System.out.printf(Locale.ROOT, "%.2f%n", claw.getPosition());
        }
    }
}
