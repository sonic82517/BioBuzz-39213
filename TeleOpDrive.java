public class TeleOpDrive {
    private DriveControl driveControl;
    private ShooterControl shooterControl;
    private PollenControl pollenControl;

    public TeleOpDrive(DcMotor motorLeft, DcMotor motorRight, DcMotor shooterMotor, DcMotor pollenMotor) {
        this.driveControl = new DriveControl(motorLeft, motorRight);
        this.shooterControl = new ShooterControl(shooterMotor);
        this.pollenControl = new PollenControl(pollenMotor);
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
            readJoystickInputs();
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
