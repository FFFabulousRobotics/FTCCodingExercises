import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import ftcsim.SimRobot;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        OpMode opMode = new OpMode() {
            @Override public void init() {}
            @Override public void loop() {}
        };
        SimRobot robot = new SimRobot(opMode, false);
        robot.addMotor(input.next());
        DcMotor motor = findTrainingMotor(opMode.hardwareMap);
        System.out.println(motor == null ? "CHECK_NAME" : "READY");
    }

    static DcMotor findTrainingMotor(HardwareMap hardwareMap) {
        throw new UnsupportedOperationException("TODO: findTrainingMotor");
    }
}
