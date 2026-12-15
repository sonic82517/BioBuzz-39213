package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoController;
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

    private int mode = 0;
    private int controlScheme = 0;
    private double shooterSpeed = 0.0;
    private double maxDrivePower = 0.5;
    private double leftPower = 0.0;
    private double rightPower = 0.0;
    private double rampPitch = 0.0;

    private boolean aWasPressed = false;
    private boolean bWasPressed = false;
    private boolean xWasPressed = false;
    private boolean yWasPressed = false;
    private boolean isShooterActive = false;
    private boolean rightStickUp = false;
    private boolean rightStickDown = false;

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
            sleepFunction(50);
        } else if (right_stick_y < -0.8) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, 0.0, 1.0);
            sleepFunction(50);
        }
    }

    private void readJoystickInputs() {
        left_stick_x = gamepad1.left_stick_x;
        left_stick_y = -gamepad1.left_stick_y;
        right_stick_x = gamepad1.right_stick_x;
        right_stick_y = -gamepad1.right_stick_y;
        right_trigger = gamepad1.right_trigger;
        left_trigger = gamepad1.left_trigger;
    }

    private void adjustRampPitch() {
            
        if (mode == 1){
            if (gamepad1.dpad_up) {
                rampPitch = Range.clip(rampPitch + 0.1, 0.0, 1.0);
            } else if (gamepad2.dpad_down) {
                rampPitch = Range.clip(rampPitch - 0.1, 0.0, 1.0);
            }
            RampPitchServo.setPosition(rampPitch);
        }
        else {
            if (gamepad2.dpad_up) {
                rampPitch = Range.clip(rampPitch + 0.1, 0.0, 1.0);
            } else if (gamepad2.dpad_down) {
                rampPitch = Range.clip(rampPitch - 0.1, 0.0, 1.0);
            }
            RampPitchServo.setPosition(rampPitch);
        }
        }
    

    private void setDrivePower(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    private void handlePollenIntake() {
        double intakePower = 0.0;
        if (gamepad1.b) {
            intakePower = 1.0;
        }
        pollenIntakeMotor.setPower(intakePower);
    }
    private void pollenShoot() {
        if (mode == 0){
            if (gamepad1.x && !xWasPressed) {
                isShooterActive = !isShooterActive;
            }
            xWasPressed = gamepad1.x;
    
            if (isShooterActive) {
                pollenShooterMotor.setPower(shooterSpeed);
            } else {
                pollenShooterMotor.setPower(0.0);
            }
        }
        else {
            if (gamepad2.x && !xWasPressed) {
                isShooterActive = !isShooterActive;
            }
            xWasPressed = gamepad2.x;
    
            if (isShooterActive) {
                pollenShooterMotor.setPower(shooterSpeed);
            } else {
                pollenShooterMotor.setPower(0.0);
            }
        }
    }
    
    private void handleChangeMode() {
        boolean aIsPressed = gamepad1.a;
        if (aIsPressed && !aWasPressed) {
            mode = (mode + 1) % 3;
        }
        aWasPressed = aIsPressed;
    }
    // I did this to allow cycling between the control schemes using modulo.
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
        // faiths code!!!
    }

    private void movePollenFeeder() {
        if (gamepad1.b) {
            pollenPusherServo.setPower(1.0);
        } else {
            pollenPusherServo.setPower(0.0);
        }
    }

    private void telemetryData() {
        String modeLabel = (mode == 0) ? "Slow (0.5)" : (mode == 1) ? "Medium (0.75)" : "Fast (1.0)";
        String controlSchemeLabel = (controlScheme == 0) ? "1 Player" : (controlScheme == 1) ? "Will's Control Layout" : "Trigger Driven Layout";
        telemetry.addData("Mode", modeLabel);
        telemetry.addData("Control Scheme", (controlSchemeLabel + 1));
        telemetry.addData("MotorLeft Speed", motorLeft.getPower());
        telemetry.addData("MotorRight Speed", motorRight.getPower());
        telemetry.addData("Pusher Speed", pollenPusherServo.getPower());
        telemetry.addData("Shooter Active", isShooterActive ? "Active" : "Inactive");
        telemetry.addData("Shooter Speed", shooterSpeed);
        telemetry.addData("Left Stick Y", left_stick_y);
        telemetry.addData("Left Stick X", left_stick_x);
        telemetry.addData("Right Stick X", right_stick_x);
        telemetry.addData("Right Stick Y", right_stick_y);
        telemetry.update();
    }

    private void initialSetup() {
        motorLeft.setDirection(DcMotor.Direction.REVERSE);
        maxDrivePower = 0.5;
        mode = 0;
        shooterSpeed = 0.0;
        controlScheme = 0;
        rampPitch = 0.0;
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
            handleDpadInputs();
            handleChangeMode();
            handleChangeScheme();
            handleSchemeSelection();
            handleModeSelection();
            pollenShoot();
            handlePollenIntake();
            movePollenFeeder();
            telemetryData();
        }
    }
}
