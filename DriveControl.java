public class DriveControl {
    private DcMotor motorLeft;
    private DcMotor motorRight;
    private double maxDrivePower = 0.5;

    public DriveControl(DcMotor motorLeft, DcMotor motorRight) {
        this.motorLeft = motorLeft;
        this.motorRight = motorRight;
    }

    public void drive(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower * maxDrivePower);
        motorRight.setPower(rightPower * maxDrivePower);
    }

    public void setMaxDrivePower(double maxDrivePower) {
        this.maxDrivePower = maxDrivePower;
    }

    public double getMaxDrivePower() {
        return maxDrivePower;
    }
}
