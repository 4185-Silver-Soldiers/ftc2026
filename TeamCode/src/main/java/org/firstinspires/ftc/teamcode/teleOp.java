package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp(name="TeleOp")
public class teleOp extends LinearOpMode {

    double udJoyFixed = 0.0;
    double lrJoyFixed = 0.0;
    int currentPosFoldMotor = 0;

    public static double map(float value) {
        return ((value + 1) / 2) * (6092) - 3046;
    }

    @Override
    public void runOpMode() throws InterruptedException {

        DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
        DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
        DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");
        DcMotorEx backRight = hardwareMap.get(DcMotorEx.class, "backRight");
        DcMotorEx flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        DcMotorEx intakeBrush = hardwareMap.get(DcMotorEx.class, "intakeBrush");
        DcMotorEx intakeFoldMotor = hardwareMap.get(DcMotorEx.class, "intakeFoldMotor");
        Servo ramp = hardwareMap.get(Servo.class, "ramp");

        int currentPosfl = 0;
        int currentPosfr = 0;
        int currentPosbl = 0;
        int currentPosbr = 0;


        frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intakeFoldMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intakeFoldMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        waitForStart();
        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeFoldMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        while (opModeIsActive()){
            udJoyFixed = map(-gamepad1.right_stick_y);
            lrJoyFixed = map(-gamepad1.right_stick_x);


            if (gamepad1.a) {
                currentPosfl = frontLeft.getCurrentPosition();
                currentPosfr = frontRight.getCurrentPosition();
                currentPosbl = backLeft.getCurrentPosition();
                currentPosbr = frontRight.getCurrentPosition();
            }
            if (gamepad1.b) {
                frontLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frontRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                backLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                backRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frontLeft.setVelocity(3500);
                frontRight.setVelocity(3500);
                backLeft.setVelocity(3500);
                backRight.setVelocity(3500);
                frontLeft.setTargetPosition(currentPosfl);
                frontRight.setTargetPosition(currentPosfr);
                backLeft.setTargetPosition(currentPosbl);
                backRight.setTargetPosition(currentPosbr);
                while (frontLeft.isBusy() && frontRight.isBusy() && backLeft.isBusy() && backRight.isBusy()) sleep(10);
                frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }

            if (!(gamepad1.left_stick_x == 0)){

                if (gamepad1.left_trigger_pressed) {
                    frontLeft.setVelocity(map((float) (gamepad1.left_stick_x * 0.5)));
                    frontRight.setVelocity(map((float) (gamepad1.left_stick_x * 0.5)));
                    backLeft.setVelocity(map((float) (gamepad1.left_stick_x * 0.5)));
                    backRight.setVelocity(map((float) (gamepad1.left_stick_x * 0.5)));
                } else {
                    frontLeft.setVelocity(map(gamepad1.left_stick_x));
                    frontRight.setVelocity(map(gamepad1.left_stick_x));
                    backLeft.setVelocity(map(gamepad1.left_stick_x));
                    backRight.setVelocity(map(gamepad1.left_stick_x));
                }

            } else {

                if (gamepad1.left_trigger_pressed){
                    frontLeft.setVelocity((udJoyFixed - lrJoyFixed) * 0.5);
                    frontRight.setVelocity((-udJoyFixed - lrJoyFixed) * 0.5);
                    backLeft.setVelocity((udJoyFixed + lrJoyFixed) * 0.5);
                    backRight.setVelocity((-udJoyFixed + lrJoyFixed) * 0.5);
                } else {
                    frontLeft.setVelocity(udJoyFixed - lrJoyFixed);
                    frontRight.setVelocity((-udJoyFixed - lrJoyFixed));
                    backLeft.setVelocity(udJoyFixed + lrJoyFixed);
                    backRight.setVelocity(-udJoyFixed + lrJoyFixed);
                }
            }

            if (gamepad1.backWasPressed()){
                frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                sleep(10);
                frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }
            if (gamepad1.x){
                flywheel.setPower(-1); // Thanks Mak
            } else {
                flywheel.setPower(0);
            }

            if (gamepad1.dpad_right){
                intakeBrush.setPower(1); // Thanks Mak
            } else if(gamepad1.dpad_left) {
                intakeBrush.setPower(-1);
            } else {
                intakeBrush.setPower(0);
            }

            if (gamepad1.dpad_up){
                intakeFoldMotor.setVelocity(1200);
                sleep(600);
                intakeFoldMotor.setVelocity(0);
            }
            if (gamepad1.dpad_down) {
                intakeFoldMotor.setVelocity(-1200);
                sleep(600);
                intakeFoldMotor.setVelocity(0);
            }
            else {
                intakeFoldMotor.setVelocity(0);
            }
            boolean up = true;

            if (!up && gamepad1.startWasPressed()){
                ramp.setPosition(0);
                up = true;
            } else if (up && gamepad1.startWasPressed()){
                ramp.setPosition(130);
                up = false;
            }

        }
    }

    public double slowramp(int target){
        int i = 0;
        while (!(i == target)){
           // int sum = frontLeft.getCurrentPosition() + frontRight.getCurrentPosition() + backLeft.getCurrentPosition() + frontRight.getCurrentPosition();



        }
        return 0;
    }
}
