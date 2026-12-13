package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

public class DriveControl {

    private DcMotor motorLeft;
    private DcMotor motorRight;

    private float left_stick_x;
    private float left_stick_y;
    private float right_stick_x;
    private float right_stick_y;
    private float right_trigger;
    private float left_trigger;

    private int mode = 0;
    private int controlScheme = 0;
    private double shooterSpeed = 0.0;
    private double maxDrivePower = 0.5;
    private double leftPower = 0.0;
    private double rightPower = 0.0;

    private boolean aWasPressed = false;
    private boolean bWasPressed = false;
    private boolean xWasPressed = false;
    private boolean yWasPressed = false;
    private boolean isShooterActive = false;
    private boolean rightStickUp = false;
    private boolean rightStickDown = false;

    public DriveControl(DcMotor motorLeft, DcMotor motorRight) {
        this.motorLeft = motorLeft;
        this.motorRight = motorRight;
    }

    private void handleDpadInputs() {
        if (gamepad1.dpad_right) {
            leftPower = maxDrivePower;
            rightPower = -maxDrivePower;
        } else if (gamepad1.dpad_left) {
            leftPower = -maxDrivePower;
            rightPower = maxDrivePower;
        } else if (gamepad1.dpad_down) {
            leftPower = -maxDrivePower;
            rightPower = -maxDrivePower;
        } else if (gamepad1.dpad_up) {
            leftPower = maxDrivePower;
            rightPower = maxDrivePower;
        }
    }

    private void handleShooterSpeed() {
        if (right_stick_y > 0.8) {
            shooterSpeed = Range.clip(shooterSpeed + 0.1, 0.0, 1.0);
        } else if (right_stick_y < -0.8) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, 0.0, 1.0);
        }
    }

    public void readJoystickInputs() {
        left_stick_x = gamepad1.left_stick_x;
        left_stick_y = -gamepad1.left_stick_y;
        right_stick_x = gamepad1.right_stick_x;
        right_stick_y = -gamepad1.right_stick_y;
        right_trigger = gamepad1.right_trigger;
        left_trigger = gamepad1.left_trigger;
    }

    public void setDrivePower(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    public void handleChangeMode() {
        boolean aIsPressed = gamepad1.a;
        if (aIsPressed && !aWasPressed) {
            mode = (mode + 1) % 3;
        }
        aWasPressed = aIsPressed;
    }

    public void handleChangeScheme() {
        boolean yIsPressed = gamepad1.y;
        if (yIsPressed && !yWasPressed) {
            controlScheme = (controlScheme + 1) % 3;
        }
        yWasPressed = yIsPressed;
    }

    public void handleModeSelection() {
        if (mode == 0) {
            maxDrivePower = 0.5;
        } else if (mode == 1) {
            maxDrivePower = 0.75;
        } else if (mode == 2) {
            maxDrivePower = 1.0;
        }
    }

    public void handleSchemeSelection() {
        if (controlScheme == 0) {
            defaultControlScheme();
        } else if (controlScheme == 1) {
            secondaryControlScheme();
        } else if (controlScheme == 2) {
            thirdControlScheme();
        }
    }

    private void defaultControlScheme() {
        double drive = left_stick_y * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;
        leftPower = Range.clip(drive + turn, -1.0, 1.0);
        rightPower = Range.clip(drive - turn, -1.0, 1.0);
        handleDpadInputs();
        handleShooterSpeed();
        setDrivePower(leftPower, rightPower);
    }

    private void secondaryControlScheme() {
        double drive = left_stick_y * maxDrivePower;
        double turn = right_stick_x * maxDrivePower;
        leftPower = Range.clip(drive + turn, -1.0, 1.0);
        rightPower = Range.clip(drive - turn, -1.0, 1.0);
        handleDpadInputs();
        handleShooterSpeed();
        setDrivePower(leftPower, rightPower);
    }

    private void thirdControlScheme() {
        double drive = (right_trigger - left_trigger) * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;
        leftPower = Range.clip(drive + turn, -1.0, 1.0);
        rightPower = Range.clip(drive - turn, -1.0, 1.0);
        handleDpadInputs();
        handleShooterSpeed();
        setDrivePower(leftPower, rightPower);
    }

    public void initialSetup() {
        motorLeft.setDirection(DcMotor.Direction.REVERSE);
        maxDrivePower = 0.5;
        mode = 0;
        shooterSpeed = 0.0;
        controlScheme = 0;
    }
}
