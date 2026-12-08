package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.ServoController;
import com.qualcomm.robotcore.hardware.



@TeleOp(name = "AutoOpMode", group = "Tuff")
public class AutoOpMode extends LinearOpMode {
    private DcMotor motorLeft;
    private DcMotor motorRight;

    @Override
    public void runOpMode() {
        motorRight = hardwareMap.get(DcMotor.class, "motorRight");
        motorLeft = hardwareMap.get(DcMotor.class, "motorLeft");
        ControlHub_ServoController = hardwareMap.get(ServoController.class, "Control Hub");
        maxDrivePower = 1;
        waitForStart();
        if (opModeIsActive()) {
            ControlHub_ServoController.pwmEnable();
            while (opModeIsActive()) {
               
            }
}
