package org.firstinspires.ftc.teamcode;


import android.speech.tts.TextToSpeech;
import java.util.Locale;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "TeleOpDrive", group = "Tuff")
public class TeleOpDrive extends LinearOpMode {

    private DcMotor motorLeft;
    private DcMotor motorRight;
    private DcMotor pollenIntakeMotor;
    private DcMotor pollenShooterMotor;
    private CRServo pollenPusherServo;
    

    private float left_stick_x;
    private float left_stick_y;
    private float right_stick_x;
    private float right_stick_y;

    private double maxDrivePower = 0.5;
    private int mode = 0;
    private double shooterSpeed = 0.0;
    private boolean aWasPressed = false;
    private boolean bWasPressed = false;
    private boolean xWasPressed = false;
    private boolean booleanShoot = false;

    private void joystickInputs() {
        left_stick_x = gamepad1.left_stick_x;
        left_stick_y = -gamepad1.left_stick_y;
        right_stick_x = gamepad1.right_stick_x;
        right_stick_y = -gamepad1.right_stick_y;
    }

    private void defaultControlInputs() {
        double drive = left_stick_y * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;
        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);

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
        if (right_stick_y == 1) {
            shooterSpeed = Range.clip(shooterSpeed + 0.1, -1.0, 1.0); 
        } else if (right_stick_y == -1) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, -1.0, 1.0); 
        }

        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    private void pollenIntake() {
        double intakePower = 0.0;

        if (gamepad1.y || gamepad1.b) {
            intakePower = 1.0;
        }

        pollenIntakeMotor.setPower(intakePower);
    }

    private void pollenShoot() {
        if (gamepad1.x) {
            booleanShoot = true;
        }
        if (booleanShoot) {
            pollenShooterMotor.setPower(shooterSpeed);
        }
    }

    private void changeMode() {
        boolean aIsPressed = gamepad1.a;
        if (aIsPressed && !aWasPressed) {
            mode = (mode + 1) % 2;
        }
        aWasPressed = aIsPressed;
    }
    
    
    
    
    private void controlScheme() {
        if (controlScheme == 0){
            defaultControlInputs();
        } else if (controlScheme == 1){
            secondaryControlScheme();
        } else if (controlScheme == 2){
            thirdControlScheme();
        }
    }

    
    
    
    
    
    private void modeSelection() {
        if (mode == 0) {
            maxDrivePower = 0.5;
        } else {
            maxDrivePower = 1.0;
        }
    }

    





    private void movePollenPusher() {
        // Removed pollenIntakeMotor.setPower() so pollenIntake() isn't overwritten when B isn't held
        if (gamepad1.b) {
            pollenPusherServo.setPower(1.0);
        } else {
            pollenPusherServo.setPower(0.0);
        }
        bWasPressed = gamepad1.b;
    }

    private void telemetryData() {
        telemetry.addData("Mode", mode == 0 ? "Slow (0.5)" : "Fast (1.0)");
        telemetry.addData("MotorLeft Speed", motorLeft.getPower());
        telemetry.addData("MotorRight Speed", motorRight.getPower());
        telemetry.addData("Pusher Speed", pollenPusherServo.getPower());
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
        shooterSpeed = 0;
        androidTextToSpeech.initialize;


    }

    @Override
    public void runOpMode() {
        motorRight = hardwareMap.get(DcMotor.class, "motorRight");
        motorLeft = hardwareMap.get(DcMotor.class, "motorLeft");
        pollenIntakeMotor = hardwareMap.get(DcMotor.class, "pollenIntakeMotor");
        pollenShooterMotor = hardwareMap.get(DcMotor.class, "pollenShooterMotor");
        pollenPusherServo = hardwareMap.get(CRServo.class, "pollenPusherServo");

        initialSetup();

        waitForStart();

        while (opModeIsActive()) {
            joystickInputs();
            changeMode();            
            pollenShoot();
            modeSelection();
            pollenIntake();
            movePollenPusher();
            telemetryData();
        }
    }
}
