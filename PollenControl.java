package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;

public class PollenControl {

    private DcMotor pollenIntakeMotor;
    private DcMotor pollenShooterMotor;
    private CRServo pollenPusherServo;

    private boolean xWasPressed = false;
    private boolean isShooterActive = false;

    public PollenControl(DcMotor pollenIntakeMotor, DcMotor pollenShooterMotor, CRServo pollenPusherServo) {
        this.pollenIntakeMotor = pollenIntakeMotor;
        this.pollenShooterMotor = pollenShooterMotor;
        this.pollenPusherServo = pollenPusherServo;
    }

    public void pollenShoot() {
        if (gamepad1.x && !xWasPressed) {
            isShooterActive = !isShooterActive;
        }
        xWasPressed = gamepad1.x;

        if (isShooterActive) {
            pollenShooterMotor.setPower(0.5); // Adjust power as needed
        } else {
            pollenShooterMotor.setPower(0.0);
        }
    }

    public void handlePollenIntake() {
        double intakePower = 0.0;
        if (gamepad1.b) {
            intakePower = 1.0;
        }
        pollenIntakeMotor.setPower(intakePower);
    }

    public void movePollenFeeder() {
        if (gamepad1.b) {
            pollenPusherServo.setPower(1.0);
        } else {
            pollenPusherServo.setPower(0.0);
        }
    }

    public void initialSetup() {
        pollenIntakeMotor.setPower(0.0);
        pollenShooterMotor.setPower(0.0);
        pollenPusherServo.setPower(0.0);
    }
}
