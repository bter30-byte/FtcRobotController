package org.firstinspires.ftc.teamcode;
//package org.firstinspires.ftc.teamcode.lessons;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.SwitchableLight;


@TeleOp(name = "Final", group = "Lessons")
@Disabled


    public class Final extends LinearOpMode {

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
}