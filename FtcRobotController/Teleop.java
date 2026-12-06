package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;


@TeleOp(name = "TeleOp")
public class Teleop extends LinearOpMode {


   double udJoyFixed = 0.0;
   double lrJoyFixed = 0.0;
   
   
   public static double map(float value) {
        if (value == 0) {
            return 0;
        }
    return ((value + 1) / 2) * 6092 - 3046;
    }


   @Override
   public void runOpMode() throws InterruptedException {


       DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
       DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
       DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");
       DcMotorEx backRight = hardwareMap.get(DcMotorEx.class, "backRight");

       frontLeft.setDirection(DcMotor.Direction.REVERSE);
       backLeft.setDirection(DcMotor.Direction.REVERSE);
       frontRight.setDirection(DcMotor.Direction.FORWARD);
       backRight.setDirection(DcMotor.Direction.FORWARD);


       //DcMotorEx flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
       DcMotorEx Intake = hardwareMap.get(DcMotorEx.class, "Intake");
       
       
       frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
       frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
       backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
       backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


       int currentPosfl = 0;
       int currentPosfr = 0;
       int currentPosbl = 0;
       int currentPosbr = 0;


       // Reset drive encoders
       frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
       frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
       backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
       backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


       // Initialize motor modes
       //flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       Intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


       waitForStart();


       frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


       while (opModeIsActive()) {


           udJoyFixed = map((float) -deadZone(gamepad1.right_stick_y));
           lrJoyFixed = map((float) deadZone(gamepad1.right_stick_x));


           // Save current encoder positions
           if (gamepad1.aWasPressed()) {
               currentPosfl = frontLeft.getCurrentPosition();
               currentPosfr = frontRight.getCurrentPosition();
               currentPosbl = backLeft.getCurrentPosition();
               currentPosbr = backRight.getCurrentPosition();
           }


           // Return to saved encoder positions
           if (gamepad1.bWasPressed()) {


               frontLeft.setTargetPosition(currentPosfl);
               frontRight.setTargetPosition(currentPosfr);
               backLeft.setTargetPosition(currentPosbl);
               backRight.setTargetPosition(currentPosbr);


               frontLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
               frontRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
               backLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
               backRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);


               frontLeft.setVelocity(3500);
               frontRight.setVelocity(3500);
               backLeft.setVelocity(3500);
               backRight.setVelocity(3500);


               while (opModeIsActive() &&
                       (frontLeft.isBusy() || frontRight.isBusy()
                               || backLeft.isBusy() || backRight.isBusy())) {
                   idle();
                }
                   if (gamepad2.y) {
                    Intake.setPower(1);
                } else {
                    Intake.setPower(0);
                }



               frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
               frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
               backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
               backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
           }


           // Strafing
           if (Math.abs(gamepad1.left_stick_x) > 0.05) {
                double strafe = map((float) deadZone(gamepad1.left_stick_x));
                if (gamepad1.left_trigger > 0.1) {
                    strafe *= 0.5;
                }
                frontLeft.setVelocity(strafe);
                frontRight.setVelocity(-strafe);
                backLeft.setVelocity(-strafe);
                backRight.setVelocity(strafe);
            
            
            } else {


               // Driving and turning
               if (gamepad1.left_trigger > 0.1) {


                   frontLeft.setVelocity((udJoyFixed - lrJoyFixed) * 0.5);
                   frontRight.setVelocity((-udJoyFixed + lrJoyFixed) * 0.5);
                   backLeft.setVelocity((udJoyFixed - lrJoyFixed) * 0.5);
                   backRight.setVelocity((-udJoyFixed + lrJoyFixed) * 0.5);


               } else {


                   frontLeft.setVelocity(udJoyFixed - lrJoyFixed);
                   frontRight.setVelocity(-udJoyFixed + lrJoyFixed);
                   backLeft.setVelocity(udJoyFixed - lrJoyFixed);
                   backRight.setVelocity(-udJoyFixed + lrJoyFixed);
               }
           }


           // Reset encoders
           if (gamepad1.backWasPressed()) {
            currentPosfl = 0;
            currentPosfr = 0;
            currentPosbl = 0;
            currentPosbr = 0;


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


           // Flywheel
            //if (gamepad2.x) {
                //flywheel.setPower(1);
            //} else {
                //flywheel.setPower(0);
            //}


           telemetry.addData("Front Left", frontLeft.getCurrentPosition());
           telemetry.addData("Front Right", frontRight.getCurrentPosition());
           telemetry.addData("Back Left", backLeft.getCurrentPosition());
           telemetry.addData("Back Right", backRight.getCurrentPosition());


           telemetry.update();
       }
   }
   public double deadZone(double value) {
    if (Math.abs(value) < 0.05) {
        return 0;
    }
    return value;
}
}


