import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import ftcsim.SimRobot;
import java.util.Locale;
import java.util.Scanner;

@TeleOp(name = "Training Bench Motor")
class BenchMotor extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.get(DcMotor.class, "Motor");
        telemetry.addData("status", "READY");
        telemetry.update();
        waitForStart();
        try {
            while (opModeIsActive()) {
                double power = benchPower(gamepad1.left_stick_y);
                motor.setPower(power);
                telemetry.addData("power", "%.2f", power == 0.0 ? 0.0 : power);
                telemetry.addData("encoder", motor.getCurrentPosition());
                telemetry.update();
            }
        } finally {
            motor.setPower(0.0);
        }
    }

    static double benchPower(float stickY) {
        // 复用第 4 周的摇杆处理，再限制台架功率。
        throw new UnsupportedOperationException("TODO: benchPower");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        int frames = input.nextInt();
        BenchMotor opMode = new BenchMotor();
        SimRobot robot = new SimRobot(opMode, false);
        DcMotor motor = robot.addMotor("Motor");
        try {
            robot.init();
            robot.start();
            for (int i = 0; i < frames; i++) {
                opMode.gamepad1.left_stick_y = input.nextFloat();
                robot.step();
            }
        } finally {
            robot.stop();
        }
        System.out.println("FINAL " + motor.getCurrentPosition());
    }
}
