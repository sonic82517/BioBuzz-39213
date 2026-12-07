package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.ServoController;

@TeleOp(name = "ok (Blocks to Java)", group = "Tuff")
public class ok extends LinearOpMode {

  private DcMotor motorTest;
  private ServoController ControlHub_ServoController;

  /**
   * This function is executed when this Op Mode is selected from the Driver Station.
   */
  @Override
  public void runOpMode() {
    motorTest = hardwareMap.get(DcMotor.class, "motorTest");
    ControlHub_ServoController = hardwareMap.get(ServoController.class, "Control Hub");
    maxDrivePower = 1;
    waitForStart();
    if (opModeIsActive()) {
      ControlHub_ServoController.pwmEnable();
      while (opModeIsActive()) {
        telemetryData();
      }
    }
  }

  /**
   * This function gathers controller inputs and assigns them to robot movement
   */
  private void robotControls() {
    float left_stick_x;
    float left_stick_y;
    float right_stick_x;
    float right_stick_y;

    left_stick_x = gamepad1.left_stick_x;
    left_stick_y = gamepad1.left_stick_y;
    right_stick_x = gamepad1.right_stick_x;
    right_stick_y = gamepad1.right_stick_y;
  }

  private void processControlInputs(){
    motorLeft.setPower()
  }
  /**
   * This function takes all telemetry from different variables and updates the terminal with key statistics
   */
  private void telemetryData() {
    double SpeedOfMotor;

    telemetry.addData("motor", SpeedOfMotor);
    telemetry.addData("Left Stick Y", left_stick_y)
    telemetry.addData("Left Stick X", left_stick_x)
    telemetry.addData("Right Stick X", right_stick_x)
    telemetry.addData("Right Stick Y", right_stick_x)    
    telemetry.update();
  }
}
