package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "TeleOpDrive", group = "Tuff")
public class TeleOpDrive extends LinearOpMode {

    private DcMotor motorLeft;
    private DcMotor motorRight;
    private DcMotor pollenIntakeMotor;
    private DcMotor pollenShooterMotor;
    private CRServo pollenPusherServo;

    private DriveControl driveControl;
    private pollenControl pollenControl;
    private TelemetryControl telemetryControl;

    @Override
    public void runOpMode() {
        motorRight = hardwareMap.get(DcMotor.class, "motorRight");
        motorLeft = hardwareMap.get(DcMotor.class, "motorLeft");
        pollenIntakeMotor = hardwareMap.get(DcMotor.class, "pollenIntakeMotor");
        pollenShooterMotor = hardwareMap.get(DcMotor.class, "pollenShooterMotor");
        pollenPusherServo = hardwareMap.get(CRServo.class, "pollenPusherServo");

        driveControl = new DriveControl(motorLeft, motorRight);
        pollenControl = new PollenControl(pollenIntakeMotor, pollenShooterMotor, pollenPusherServo);
        telemetryControl = new TelemetryControl(telemetry, motorLeft, motorRight, pollenPusherServo);

        driveControl.initialSetup();
        pollenControl.initialSetup();

        waitForStart();
        while (opModeIsActive()) {
            driveControl.readJoystickInputs();
            driveControl.handleChangeMode();
            driveControl.handleChangeScheme();
            driveControl.handleSchemeSelection();
            driveControl.handleModeSelection();
            driveControl.defaultControlScheme(); // or other schemes as needed

            pollenControl.pollenShoot();
            pollenControl.handlePollenIntake();
            pollenControl.movePollenFeeder();

            telemetryControl.telemetryData();
        }
    }
}
