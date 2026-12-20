package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp(name="TeleOp")
public class teleOp extends LinearOpMode {

    
    Common common;

    @Override
    public void runOpMode() throws InterruptedException {
        common = new Common();
        common.Init(false, hardwareMap, telemetry);
        waitForStart();
        while (opModeIsActive()){

            if (gamepad1.a) {
                common.checkpoint(true);
            }
            if (gamepad1.b) {
                common.checkpoint(false);
            }

            if (gamepad1.backWasPressed()){
                common.resetMotors();
            }

            if (gamepad1.x){
                common.flywheel.setPower(-1); // Thanks Mak
            } else {
                common.flywheel.setPower(0);
            }

            if (gamepad1.dpad_right){
                common.intakeBrush.setPower(1); // Thanks Mak
            } else if(gamepad1.dpad_left) {
                common.intakeBrush.setPower(-1);
            } else {
                common.intakeBrush.setPower(0);
            }

            if (gamepad1.dpad_up){
                common.intakeFold();
                common.ramp();
            }


            common.translationalMvmt(gamepad1.right_stick_x,  gamepad1.right_stick_y, gamepad1.left_trigger);
            common.rot(gamepad1.left_stick_x, gamepad1.left_trigger);

        }
    }

}
