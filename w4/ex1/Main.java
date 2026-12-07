import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import ftcsim.SimRobot;
import java.util.Locale;
import java.util.Scanner;

class Intake {
    private DcMotor motor;
    private DigitalChannel beam;

    Intake(DcMotor motor, DigitalChannel beam) {
        throw new UnsupportedOperationException("TODO: configure Intake");
    }

    void update(boolean enabled, boolean collect, boolean eject) {
        throw new UnsupportedOperationException("TODO: update");
    }

    static int intakeCommand(boolean enabled, boolean collect, boolean eject, boolean blocked) {
        // 在这里复用第 2 周的方法。
        throw new UnsupportedOperationException("TODO: intakeCommand");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int frames = input.nextInt();
        OpMode opMode = new OpMode() {
            @Override public void init() {}
            @Override public void loop() {}
        };
        SimRobot robot = new SimRobot(opMode);
        DcMotor motor = opMode.hardwareMap.get(DcMotor.class, "intake");
        DigitalChannel beam = opMode.hardwareMap.get(DigitalChannel.class, "beamBreak");
        // 从非输入模式开始，检查构造方法是否配置了传感器。
        beam.setMode(DigitalChannel.Mode.OUTPUT);
        Intake intake = new Intake(motor, beam);
        for (int i = 0; i < frames; i++) {
            boolean enabled = input.nextBoolean();
            boolean collect = input.nextBoolean();
            boolean eject = input.nextBoolean();
            robot.setDigitalInput("beamBreak", input.nextBoolean());
            intake.update(enabled, collect, eject);
            double power = motor.getPower();
            System.out.printf(Locale.ROOT, "%.2f%n", power == 0.0 ? 0.0 : power);
        }
    }
}
