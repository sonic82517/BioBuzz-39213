package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.ServoController;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "TeleOpDrive", group = "Tuff")
public class TeleOpDrive extends LinearOpMode {

    private DcMotor motorLeft;
    private DcMotor motorRight;
    private ServoController ControlHub_ServoController;

    // Class-level variables so all methods can share them
    private float left_stick_x;
    private float left_stick_y;
    private float right_stick_x;
    private float right_stick_y;

    private double maxDrivePower = 1.0;
    private int mode = 0;
    private boolean aWasPressed = false;

    /**
     * Gathers controller inputs and assigns them to class variables
     */
    private void robotInputs() {
        left_stick_x = gamepad1.left_stick_x;
        left_stick_y = -gamepad1.left_stick_y;
        right_stick_x = gamepad1.right_stick_x;
        right_stick_y = -gamepad1.right_stick_y;
    }

    private void processControlInputs() {
        double drive = left_stick_y * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;

        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);

        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    /**
     * Updates the Driver Station telemetry with key information
     */
    private void telemetryData() {
        telemetry.addData("Mode", mode == 0 ? "Slow (0.5)" : "Fast (1.0)");
        telemetry.addData("MotorLeft Speed", motorLeft.getPower());
        telemetry.addData("MotorRight Speed", motorRight.getPower());
        telemetry.addData("Left Stick Y", left_stick_y);
        telemetry.addData("Left Stick X", left_stick_x);
        telemetry.addData("Right Stick X", right_stick_x);
        telemetry.addData("Right Stick Y", right_stick_y);
        telemetry.update();
    }


    private void movePollenIntake{
        boolean bIsPressed = gamepad1.a;
        if (bIsPressed && !bWasPressed) {
            
        }
    }
    private void changeMode() {
        boolean aIsPressed = gamepad1.a;
        if (aIsPressed && !aWasPressed) {
            mode = (mode + 1) % 2;
        }
        aWasPressed = aIsPressed;
    }

    private void modeSelection() {
        if (mode == 0) {
            maxDrivePower = 0.5;
        } else if (mode == 1) {
            maxDrivePower = 1.0;
        }
    }

    @Override
    public void runOpMode() {
        motorRight = hardwareMap.get(DcMotor.class, "motorRight");
        motorLeft = hardwareMap.get(DcMotor.class, "motorLeft");
        ControlHub_ServoController = hardwareMap.get(ServoController.class, "Control Hub");

        maxDrivePower = 1.0;
        mode = 0;

        waitForStart();

        if (opModeIsActive()) {
            ControlHub_ServoController.pwmEnable();
            while (opModeIsActive()) {
                robotInputs();
                changeMode();
                modeSelection();
                processControlInputs();
                telemetryData();
            }
        }
    }
}
