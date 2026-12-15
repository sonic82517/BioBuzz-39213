package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
// REMOVED: Unused ServoController import
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "TeleOpDrive", group = "Tuff")
public class TeleOpDrive extends LinearOpMode {

    private DcMotor motorLeft;
    private DcMotor motorRight;
    private DcMotor pollenIntakeMotor;
    private DcMotor pollenShooterMotor;
    private CRServo pollenPusherServo;
    private Servo RampPitchServo;

    private float left_stick_x;
    private float left_stick_y;
    private float right_stick_x;
    private float right_stick_y;
    private float right_trigger;
    private float left_trigger;
    private float left_stick_x2;
    private float left_stick_y2;
    private float right_stick_x2;
    private float right_stick_y2;
    private float right_trigger2;
    private float left_trigger2;

    private int mode = 0;
    private int players = 0;
    private int controlScheme = 0;
    private double shooterSpeed = 0.0;
    private double maxDrivePower = 0.5;
    // REMOVED: Unused class-level leftPower/rightPower fields (driving is handled directly via setDrivePower)
    private double rampPitch = 0.0;
    // ADDED: Timestamp tracker to replace blocking Thread.sleep() in shooter speed adjustments
    private long lastSpeedAdjustMs = 0;

    private boolean aWasPressed = false;
    private boolean yWasPressed = false;
    private boolean xWasPressed = false;
    // REMOVED: Unused bWasPressed, rightStickUp, rightStickDown variables
    // ADDED: Edge-detection flags so holding left_bumper or dpad buttons doesn't spam-trigger every loop
    private boolean leftBumper1WasPressed = false;
    private boolean dpad1UpWasPressed = false;
    private boolean dpad1DownWasPressed = false;
    private boolean dpad2UpWasPressed = false;
    private boolean dpad2DownWasPressed = false;
    private boolean isShooterActive = false;

    private void handlePlayerCount() {
        // CHANGED: Added edge detection so holding left_bumper only toggles once per press
        boolean leftBumperPressed = gamepad1.left_bumper;
        if (leftBumperPressed && !leftBumper1WasPressed) {
            // FIXED: Changed '% 1' (which always evaluated to 0) to '% 2' so players actually toggles between 0 and 1
            players = (players + 1) % 2;
        }
        leftBumper1WasPressed = leftBumperPressed;
    }

    // CHANGED: Renamed from handleDpadInputs() and made it return a boolean so control schemes know not to overwrite D-pad driving
    private boolean applyDpadDriveIfPressed() {
        double left = 0.0;
        double right = 0.0;
        boolean dpadActive = false;

        if (gamepad1.dpad_right) {
            left = maxDrivePower;
            right = -maxDrivePower;
            dpadActive = true;
        } else if (gamepad1.dpad_left) {
            left = -maxDrivePower;
            right = maxDrivePower;
            dpadActive = true;
        } else if (gamepad1.dpad_down) {
            left = -maxDrivePower;
            right = -maxDrivePower;
            dpadActive = true;
        } else if (gamepad1.dpad_up) {
            left = maxDrivePower;
            right = maxDrivePower;
            dpadActive = true;
        }

        // FIXED: Actually applies the D-pad motor powers instead of letting joystick schemes wipe them out
        if (dpadActive) {
            setDrivePower(left, right);
        }
        return dpadActive;
    }

    private void handleShooterSpeed() {
        // FIXED: Replaced blocking sleepFunction(50) with a non-blocking 150ms cooldown so the rest of the robot doesn't freeze while adjusting speed
        long now = System.currentTimeMillis();
        if (now - lastSpeedAdjustMs < 150) {
            return;
        }

        // CLEANED UP: Simplified duplicate if/else blocks using already-inverted right_stick_y / right_stick_y2 variables
        double stickY = (players == 0) ? right_stick_y : right_stick_y2;
        if (stickY > 0.8) {
            shooterSpeed = Range.clip(shooterSpeed + 0.1, 0.0, 1.0);
            lastSpeedAdjustMs = now;
        } else if (stickY < -0.8) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, 0.0, 1.0);
            lastSpeedAdjustMs = now;
        }
    }

    private void readJoystickInputs() {
        left_stick_x = gamepad1.left_stick_x;
        left_stick_y = -gamepad1.left_stick_y;
        right_stick_x = gamepad1.right_stick_x;
        right_stick_y = -gamepad1.right_stick_y;
        right_trigger = gamepad1.right_trigger;
        left_trigger = gamepad1.left_trigger;

        left_stick_x2 = gamepad2.left_stick_x;
        left_stick_y2 = -gamepad2.left_stick_y;
        right_stick_x2 = gamepad2.right_stick_x;
        right_stick_y2 = -gamepad2.right_stick_y;
        right_trigger2 = gamepad2.right_trigger;
        left_trigger2 = gamepad2.left_trigger;
    }

    private void adjustRampPitch() {
        // FIXED: Added edge detection to 1-player D-pad up/down and 2-player D-pad down so holding the button steps by 0.1 instead of jumping instantly to 0.0 or 1.0
        if (players == 0) {
            boolean upNow = gamepad1.dpad_up;
            boolean downNow = gamepad1.dpad_down;
            if (upNow && !dpad1UpWasPressed) {
                rampPitch = Range.clip(rampPitch + 0.1, 0.0, 1.0);
            } else if (downNow && !dpad1DownWasPressed) {
                rampPitch = Range.clip(rampPitch - 0.1, 0.0, 1.0);
            }
            dpad1UpWasPressed = upNow;
            dpad1DownWasPressed = downNow;
        } else {
            boolean upNow = gamepad2.dpad_up;
            boolean downNow = gamepad2.dpad_down;
            if (upNow && !dpad2UpWasPressed) {
                rampPitch = Range.clip(rampPitch + 0.1, 0.0, 1.0);
            } else if (downNow && !dpad2DownWasPressed) {
                rampPitch = Range.clip(rampPitch - 0.1, 0.0, 1.0);
            }
            dpad2UpWasPressed = upNow;
            dpad2DownWasPressed = downNow;
        }
        RampPitchServo.setPosition(rampPitch);
    }

    private void setDrivePower(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    private void handlePollenIntake() {
        boolean bPressed = (players == 0) ? gamepad1.b : gamepad2.b;
        double intakePower = bPressed ? 1.0 : 0.0;
        pollenIntakeMotor.setPower(intakePower);
    }

    private void pollenShoot() {
        boolean xPressed = (players == 0) ? gamepad1.x : gamepad2.x;
        if (xPressed && !xWasPressed) {
            isShooterActive = !isShooterActive;
        }
        xWasPressed = xPressed;

        pollenShooterMotor.setPower(isShooterActive ? shooterSpeed : 0.0);
    }

    private void handleChangeMode() {
        boolean aIsPressed = gamepad1.a;
        if (aIsPressed && !aWasPressed) {
            mode = (mode + 1) % 3;
        }
        aWasPressed = aIsPressed;
    }

    private void handleChangeScheme() {
        boolean yIsPressed = gamepad1.y;
        if (yIsPressed && !yWasPressed) {
            controlScheme = (controlScheme + 1) % 3;
        }
        yWasPressed = yIsPressed;
    }

    private void handleModeSelection() {
        if (mode == 0) {
            maxDrivePower = 0.5;
        } else if (mode == 1) {
            maxDrivePower = 0.75;
        } else if (mode == 2) {
            maxDrivePower = 1.0;
        }
    }

    private void handleSchemeSelection() {
        if (applyDpadDriveIfPressed()) {
            return;
        }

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
        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);
        handleShooterSpeed();
        if (gamepad1.guide) {
            victoryDance();
        }
        setDrivePower(leftPower, rightPower);
    }

    private void secondaryControlScheme() {
        double drive = left_stick_y * maxDrivePower;
        double turn = right_stick_x * maxDrivePower;
        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);
        handleShooterSpeed();
        if (gamepad1.guide) {
            victoryDance();
        }
        setDrivePower(leftPower, rightPower);
    }

    private void thirdControlScheme() {
        double drive = (right_trigger - left_trigger) * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;
        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);
        handleShooterSpeed();
        if (gamepad1.guide) {
            victoryDance();
        }
        setDrivePower(leftPower, rightPower);
    }

    private void sleepFunction(int delayMillis) {
        try {
            Thread.sleep(delayMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void victoryDance() {
        setDrivePower(1.0, -1.0);
        sleepFunction(500);
        setDrivePower(-1.0, 1.0);
        sleepFunction(500);
        setDrivePower(1.0, -1.0);
        sleepFunction(500);
        setDrivePower(-1.0, 1.0);
        sleepFunction(500);
        setDrivePower(-1.0, 1.0);
        sleepFunction(2000);
        setDrivePower(1.0, -1.0);
        sleepFunction(2000);
        setDrivePower(0.0, 0.0);
    }

    private void movePollenFeeder() {
        boolean bPressed = (players == 0) ? gamepad1.b : gamepad2.b;
        pollenPusherServo.setPower(bPressed ? 1.0 : 0.0);
    }

    private void telemetryData() {
        String modeLabel = (mode == 0) ? "Slow (0.5)" : (mode == 1) ? "Medium (0.75)" : "Fast (1.0)";
        String controlSchemeLabel = (controlScheme == 0) ? "Default Control Scheme" : (controlScheme == 1) ? "Will's Control Layout" : "Trigger Driven Layout";
        String playersLabel = (players == 0) ? "1 Player" : "2 Players";
        telemetry.addData("Mode", modeLabel);
        telemetry.addData("Players", playersLabel);
        telemetry.addData("Control Scheme", controlSchemeLabel);
        // ADDED: Displays current ramp servo target position on Driver Station
        telemetry.addData("Ramp Pitch", rampPitch);
        telemetry.addData("MotorLeft Speed", motorLeft.getPower());
        telemetry.addData("MotorRight Speed", motorRight.getPower());
        telemetry.addData("Pusher Speed", pollenPusherServo.getPower());
        telemetry.addData("Current Shooter Speed", pollenShooterMotor.getPower());
        telemetry.addData("Shooter Active", isShooterActive ? "Active" : "Inactive");
        telemetry.addData("Shooter Speed", shooterSpeed);
        telemetry.addData("Gamepad 1: Left Stick Y", left_stick_y);
        telemetry.addData("Gamepad 1: Left Stick X", left_stick_x);
        telemetry.addData("Gamepad 1: Right Stick X", right_stick_x);
        telemetry.addData("Gamepad 1: Right Stick Y", right_stick_y);
        telemetry.addData("Gamepad 2: Left Stick Y", left_stick_y2);
        telemetry.addData("Gamepad 2: Left Stick X", left_stick_x2);
        telemetry.addData("Gamepad 2: Right Stick Y", right_stick_y2);
        telemetry.addData("Gamepad 2: Right Stick X", right_stick_x2);
        telemetry.update();
    }

    private void initialSetup() {
        motorLeft.setDirection(DcMotor.Direction.REVERSE);
        maxDrivePower = 0.5;
        mode = 0;
        shooterSpeed = 0.0;
        controlScheme = 0;
        rampPitch = 0.0;
        players = 0;
        RampPitchServo.setPosition(rampPitch);
    }

    @Override
    public void runOpMode() {
        motorRight = hardwareMap.get(DcMotor.class, "motorRight");
        motorLeft = hardwareMap.get(DcMotor.class, "motorLeft");
        pollenIntakeMotor = hardwareMap.get(DcMotor.class, "pollenIntakeMotor");
        pollenShooterMotor = hardwareMap.get(DcMotor.class, "pollenShooterMotor");
        pollenPusherServo = hardwareMap.get(CRServo.class, "pollenPusherServo");
        RampPitchServo = hardwareMap.get(Servo.class, "RampPitchServo");

        waitForStart();
        initialSetup();

        while (opModeIsActive()) {
            readJoystickInputs();
            handlePlayerCount();
            handleChangeMode();
            handleChangeScheme();
            handleModeSelection();
            handleSchemeSelection();
            adjustRampPitch();
            pollenShoot();
            handlePollenIntake();
            movePollenFeeder();
            telemetryData();
        }
    }
}
