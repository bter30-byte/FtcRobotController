package org.firstinspires.ftc.teamcode.lessons;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.SwitchableLight;
import com.qualcomm.robotcore.util.Range;

/*
 * LESSON 06 - Arcade Drive
 * Big idea: EXPRESSIONS. Combine variables with math to get the behavior you want.
 *
 * Left stick up/down = drive forward/back. Right stick left/right = turn.
 *   leftPower  = drive + turn
 *   rightPower = drive - turn
 * Try it on paper: what happens when drive = 1 and turn = 0? drive = 0 and turn = 1?
 *
 * ROBOT CONFIGURATION NEEDED: "left_drive" and "right_drive" (DC motors)
 */

@TeleOp(name = "L06 Arcade Drive", group = "Lessons")
@Disabled  // Hides this ORIGINAL from the menu. Delete this line in YOUR copy so your copy shows up.
public class L06_ArcadeDrive extends LinearOpMode {

    static final double BLACK_THRESHOLD = 0.05;    // halfway between floor and tape
    static final double BASE_POWER = 0.05;         // how fast to go forward
    static final double STEER_POWER = 0.03;       // how hard to correct

    @Override
    public void runOpMode() {
        DcMotor leftDrive = hardwareMap.get(DcMotor.class, "LeftMotor");
        DcMotor rightDrive = hardwareMap.get(DcMotor.class, "RightMotor");
        leftDrive.setDirection(DcMotor.Direction.REVERSE);

        double maxSpeed = 0.6;

        waitForStart();

        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.right_stick_x;

            double leftPower = drive + turn;
            double rightPower = drive - turn;


            NormalizedColorSensor colorSensor = hardwareMap.get(NormalizedColorSensor.class, "sensor_color");
            colorSensor.setGain(15);
            if (colorSensor instanceof SwitchableLight) {
                ((SwitchableLight) colorSensor).enableLight(true);
            }

            telemetry.addData("Status", "Sensor on the LEFT edge of the tape. Press START.");
            telemetry.update();
            waitForStart();

            double brightness = colorSensor.getNormalizedColors().alpha;

            if (brightness < BLACK_THRESHOLD) {
                // On the tape: steer left
                leftPower = BASE_POWER - STEER_POWER;
                rightPower = BASE_POWER + STEER_POWER;
            } else {
                // On the floor: steer right
                leftPower = BASE_POWER + STEER_POWER;
                rightPower = BASE_POWER - STEER_POWER;
            }

            leftDrive.setPower(leftPower);
            rightDrive.setPower(rightPower);

            telemetry.addData("Brightness", "%.3f", brightness);
            telemetry.addData("Seeing", brightness < BLACK_THRESHOLD ? "TAPE" : "FLOOR");
            telemetry.update();
        }
    }

//            // drive + turn could be as big as 2.0, but motors only accept -1.0 to 1.0.
//            // Range.clip() "clips" a number so it stays between a min and a max.
//            leftPower = Range.clip(leftPower, -1.0, 1.0);
//            rightPower = Range.clip(rightPower, -1.0, 1.0);
//
//            leftDrive.setPower(leftPower * maxSpeed);
//            rightDrive.setPower(rightPower * maxSpeed);
//
//            // "%.2f" means "show this decimal number with 2 digits after the point"
//            telemetry.addData("Drive / Turn", "%.2f / %.2f", drive, turn);
//            telemetry.addData("Left / Right", "%.2f / %.2f", leftPower, rightPower);
//            telemetry.update();
}