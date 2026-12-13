public class ShooterControl {
    private DcMotor shooterMotor;

    public ShooterControl(DcMotor shooterMotor) {
        this.shooterMotor = shooterMotor;
    }

    public void shoot(double power) {
        shooterMotor.setPower(power);
    }
}

