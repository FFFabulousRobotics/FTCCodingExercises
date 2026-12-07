import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import ftcsim.SimRobot;
import java.util.Locale;
import java.util.Scanner;

@Autonomous(name = "Training Encoder Drive")
class DriveAuto extends LinearOpMode {
    private final int leftTicks;
    private final int rightTicks;
    private final double power;
    private final int timeoutMs;
    volatile String result;

    DriveAuto(int leftTicks, int rightTicks, double power, int timeoutMs) {
        this.leftTicks = leftTicks;
        this.rightTicks = rightTicks;
        this.power = power;
        this.timeoutMs = timeoutMs;
    }

    @Override
    public void runOpMode() {
        DcMotor left = hardwareMap.get(DcMotor.class, "left_drive");
        DcMotor right = hardwareMap.get(DcMotor.class, "right_drive");
        waitForStart();
        if (isStopRequested()) {
            result = "STOPPED";
            return;
        }
        try {
            left.setTargetPosition(left.getCurrentPosition() + leftTicks);
            right.setTargetPosition(right.getCurrentPosition() + rightTicks);
            left.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            right.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            ElapsedTime timer = new ElapsedTime();
            left.setPower(power);
            right.setPower(power);
            result = awaitTarget(left, right, timer);
        } finally {
            left.setPower(0.0);
            right.setPower(0.0);
        }
    }

    String awaitTarget(DcMotor left, DcMotor right, ElapsedTime timer) {
        throw new UnsupportedOperationException("TODO: awaitTarget");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        DriveAuto opMode = new DriveAuto(input.nextInt(), input.nextInt(),
                input.nextDouble(), input.nextInt());
        int stopAfterSteps = input.nextInt();

        SimRobot robot = new SimRobot(opMode, false);
        DcMotor left = robot.addMotor("left_drive");
        DcMotor right = robot.addMotor("right_drive");
        try {
            robot.init();
            robot.start();
            int steps = 0;
            while (opMode.result == null && (stopAfterSteps < 0 || steps < stopAfterSteps)) {
                // 3000 ms 对应 150 步，另留一轮读取最终状态。
                if (steps >= 152) {
                    throw new IllegalStateException("Autonomous did not report a result.");
                }
                robot.step();
                steps++;
            }
        } finally {
            robot.stop();
        }
        System.out.printf(Locale.ROOT, "%s %d %d%n", opMode.result,
                left.getCurrentPosition(), right.getCurrentPosition());
    }
}
