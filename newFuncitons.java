/**
     * This is the initial setup function, this assigns the constants that are referred to in the rest of the program. 
     */ 
    private void initialSetup() {
        driveLeft.setDirection(DcMotor.Direction.REVERSE);
        isShooting = false
        maxDrivePower = 1.0;
        mode = 0;
    }


/**
     * Processes control Inputs and converts into executable motor commands.
     * New addition, Added DPAD inputs for more precise movements.
     */
    private void processControlInputs() {
        double drive = left_stick_y * maxDrivePower;
        double turn = left_stick_x * maxDrivePower;
        double leftPower = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);

        if (gamepad1.dpad_right) {
            leftPower = 1.0;
            rightPower = -1.0;
        } else if (gamepad1.dpad_left) {
            leftPower = -1.0;
            rightPower = 1.0;
        } else if (gamepad1.dpad_down) {
            leftPower = -1.0;
            rightPower = -1.0;
        } else if (gamepad1.dpad_up) {
            leftPower = 1.0;
            rightPower = 1.0;
        }
              motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }
