package org.firstinspires.ftc.teamcode;

// CHANGE: Removed unused imports (TextToSpeech, Locale, Servo, ElapsedTime)
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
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
    private float right_trigger;
    private float left_trigger;

    private int mode = 0;
    private int controlScheme = 0;
    private double shooterSpeed = 0.0;
    private double maxDrivePower = 0.5;

    private boolean aWasPressed = false;
    private boolean bWasPressed = false;
    private boolean xWasPressed = false;
    private boolean yWasPressed = false;
    private boolean booleanShoot = false;
    private boolean rightStickUp = false;
    private boolean rightStickDown = false;

    // Asigns and converts DPAD inputs into motor commands.
    private void dpadInputs() {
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
    // Assigns shooter speed state with right joystick going up or down.
    private void shooterSpeedInput() {
        if (right_stick_y > 0.8) {
            shooterSpeed = Range.clip(shooterSpeed + 0.1, 0.0, 1.0);
        } else if (right_stick_y < -0.8) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, 0.0, 1.0);
        }
    }

    // Gathers joystick inputs and assigns them to variables.
    private void joystickInputs() {
        left_stick_x = gamepad1.left_stick_x;
        left_stick_y = -gamepad1.left_stick_y;
        right_stick_x = gamepad1.right_stick_x;
        right_stick_y = -gamepad1.right_stick_y;
        right_trigger = gamepad1.right_trigger;
        left_trigger = gamepad1.left_trigger;
    }

    //  Assigns both inputs motorLeft and motorRight to parameters on the function 'setDrivePower'
    private void setDrivePower(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    // Assigns a function to the logic if the gamepad B button is true it sets intake power to full speed.
    private void pollenIntake() {
        double intakePower = 0.0;
        if (gamepad1.b) {
            intakePower = 1.0;
        }
        pollenIntakeMotor.setPower(intakePower);
    }
    // Checks if X was pressed, if true then it will set pollenShooterMotor to the current value of shooterSpeed
    private void pollenShoot() {
        if (gamepad1.x && !xWasPressed) {
            booleanShoot = !booleanShoot;
        }
        xWasPressed = gamepad1.x;

        if (booleanShoot) {
            pollenShooterMotor.setPower(shooterSpeed);
        } else {
            pollenShooterMotor.setPower(0.0);
        }
    }
    // If A button is true, it will add one to the current value of Mode
    // and when it reaches 2 (3) it resets and goes back to 0
    private void changeMode() {
        boolean aIsPressed = gamepad1.a;
        if (aIsPressed && !aWasPressed) {
            mode = (mode + 1) % 3;
        }
        aWasPressed = aIsPressed;
    }
    // if gampead 1, Y is pressed then it will add one to the control scheme, using modulo to loop back to 0 when it reaches 3.
    private void changeControlScheme() {
        boolean yIsPressed = gamepad1.y;
        if (yIsPressed && !yWasPressed) {
            controlScheme = (controlScheme + 1) % 3;
        }
        yWasPressed = yIsPressed;
    }
    // Uses logic and only runs specific control scheme assigned to value of controlScheme variable.
    private void controlScheme() {
        if (controlScheme == 0) {
            defaultControlScheme();
        } else if (controlScheme == 1) {
            secondaryControlScheme();
        } else if (controlScheme == 2) {
            thirdControlScheme();
        }
    }
    // first default control scheme
    private void defaultControlScheme() {
        double drive = left_stick_y * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;
        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);
        dpadInputs();
        
        setDrivePower(leftPower, rightPower);
    }

    private void secondaryControlScheme() {
        double drive = left_stick_y * maxDrivePower;
        double turn = right_stick_x * maxDrivePower;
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

        setDrivePower(leftPower, rightPower);

        if (right_stick_y > 0.8) {
            shooterSpeed = Range.clip(shooterSpeed + 0.1, -1.0, 1.0);
        } else if (right_stick_y < -0.8) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, -1.0, 1.0);
        }
    }

    private void thirdControlScheme() {
        double drive = (right_trigger - left_trigger) * maxDrivePower;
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

        setDrivePower(leftPower, rightPower);

        if (right_stick_y > 0.8) {
            shooterSpeed = Range.clip(shooterSpeed + 0.1, -1.0, 1.0);
        } else if (right_stick_y < -0.8) {
            shooterSpeed = Range.clip(shooterSpeed - 0.1, -1.0, 1.0);
        }
    }

    private void modeSelection() {
        if (mode == 0) {
            maxDrivePower = 0.5;
        } else if (mode == 1) {
            maxDrivePower = 0.75;
        } else if (mode == 2) {
            maxDrivePower = 1.0;
        }
    }

    private void movePollenFeeder() {
        if (gamepad1.b) {
            pollenPusherServo.setPower(1.0);
        } else {
            pollenPusherServo.setPower(0.0);
        }
        bWasPressed = gamepad1.b;
    }

    private void telemetryData() {
        String modeLabel = (mode == 0) ? "Slow (0.5)" : (mode == 1) ? "Medium (0.75)" : "Fast (1.0)";
        telemetry.addData("Mode", modeLabel);
        telemetry.addData("Control Scheme", controlScheme);
        telemetry.addData("MotorLeft Speed", motorLeft.getPower());
        telemetry.addData("MotorRight Speed", motorRight.getPower());
        telemetry.addData("Pusher Speed", pollenPusherServo.getPower());
        telemetry.addData("Shooter Active", booleanShoot);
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
            changeControlScheme();
            modeSelection();
            controlScheme();
            pollenShoot();
            pollenIntake();
            movePollenFeeder();
            telemetryData();
        }
    }
}
