package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

public class Common {

    DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
    DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
    DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");
    DcMotorEx backRight = hardwareMap.get(DcMotorEx.class, "backRight");
    DcMotorEx flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
    DcMotorEx intakeBrush = hardwareMap.get(DcMotorEx.class, "intakeBrush");
    DcMotorEx intakeFoldMotor = hardwareMap.get(DcMotorEx.class, "intakeFoldMotor");
    Servo ramp = hardwareMap.get(Servo.class, "ramp");

    int currentPosfl;
    int currentPosfr;
    int currentPosbl;
    int currentPosbr;
    boolean isIntakeUp;
    boolean isRampUp;


    private static double map(float value) {
        return ((value + 1) / 2) * (6092) - 3046;
    }

    public void translationalMvmt(float joyX, float joyY, float speedmult) {
        float speedmultfixed = 1 - speedmult;
        double udJoyFixed = map(joyY * speedmultfixed);
        double lrJoyFixed = map(joyX * speedmultfixed);

        frontLeft.setVelocity(udJoyFixed - lrJoyFixed);
        frontRight.setVelocity((-udJoyFixed - lrJoyFixed));
        backLeft.setVelocity(udJoyFixed + lrJoyFixed);
        backRight.setVelocity(-udJoyFixed + lrJoyFixed);
    }

    public void rot(float joyX, float speedmult){
        float speedmultfixed = 1 - speedmult;
        double lrJoyFixed = map(joyX * speedmultfixed);

        frontLeft.setVelocity(lrJoyFixed);
        frontRight.setVelocity(lrJoyFixed);
        backLeft.setVelocity(lrJoyFixed);
        backRight.setVelocity(lrJoyFixed);
    }

    public void resetMotors(){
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

    public void checkpoint(boolean save){
        if (save){
            currentPosfl = frontLeft.getCurrentPosition();
            currentPosfr = frontRight.getCurrentPosition();
            currentPosbl = backLeft.getCurrentPosition();
            currentPosbr = frontRight.getCurrentPosition();
        } else {
            frontLeft.setVelocity(2800);
            frontRight.setVelocity(2800);
            backLeft.setVelocity(2800);
            backRight.setVelocity(2800);
            frontLeft.setTargetPosition(currentPosfl);
            frontRight.setTargetPosition(currentPosfr);
            backLeft.setTargetPosition(currentPosbl);
            backRight.setTargetPosition(currentPosbr);
            frontLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            frontRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            backLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            backRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            while (frontLeft.isBusy() && frontRight.isBusy() && backLeft.isBusy() && backRight.isBusy()) sleep(10);
            frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    public void intakeFold(){
        if (!isIntakeUp) {
            intakeFoldMotor.setVelocity(1200);
            isIntakeUp = true;
        } else {
            intakeFoldMotor.setVelocity(-1200);
            isIntakeUp = false;
        }
        sleep(600);
        intakeFoldMotor.setVelocity(0);
    }

    public void ramp(){
        if (!isRampUp){
            ramp.setPosition(0);
            isRampUp = true;
        } else {
            ramp.setPosition(130);
            isRampUp = false;
        }
    }

    public void Init(){
        telemetry.setDisplayFormat(Telemetry.DisplayFormat.HTML);

        currentPosfl = 0;
        currentPosfr = 0;
        currentPosbl = 0;
        currentPosbr = 0;
        isIntakeUp = true;
        isRampUp = true;

        frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intakeFoldMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intakeFoldMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        sleep(50);
        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeFoldMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addData("Status", "Initialized");
        telemetry.addLine("HEY, STUPID!!!!: ");
        telemetry.addLine("<big><b><font color='#FF1100'>MAKE SURE BRUSH IS UP</font></b></big>");
        telemetry.update();
        sleep(1000);
        telemetry.addLine("<big><b><font color='#0000FF'>ANNND MAKE SURE RAMP IS UP</font></b></big>");
        telemetry.update();
    }

    private void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
