public class PollenControl {
    private DcMotor pollenMotor;

    public PollenControl(DcMotor pollenMotor) {
        this.pollenMotor = pollenMotor;
    }

    public void startPollenIntake(double power) {
        pollenMotor.setPower(power);
    }

    public void stopPollenIntake() {
        pollenMotor.setPower(0);
    }
}

