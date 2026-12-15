package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoController;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "AutoOpMode", group = "Tuff")
public class AutoOpMode extends LinearOpMode {
    private DcMotor motorLeft;
    private DcMotor motorRight;
    private DcMotor pollenIntakeMotor;
    private DcMotor pollenShooterMotor;
    private CRServo pollenPusherServo;
    private Servo RampPitchServo;

    private int mode = 0;
    private int controlScheme = 0;
    private double shooterSpeed = 0.0;
    private double maxDrivePower = 0.5;
    private double leftPower = 0.0;
    private double rightPower = 0.0;
    private double rampPitch = 0.0;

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
            
        }
    }
}
