package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.RobotLog;
import org.firstinspires.ftc.robotcore.external.Telemetry;



public class Common {

    DcMotorEx frontLeft;
    DcMotorEx frontRight;
    DcMotorEx backLeft;
    DcMotorEx backRight;
    DcMotorEx flywheel;
    DcMotorEx intakeBrush;
    DcMotorEx intakeFoldMotor;
    Servo ramp;

    int currentPosfl;
    int currentPosfr;
    int currentPosbl;
    int currentPosbr;
    boolean isIntakeUp;
    boolean isRampUp;
    static final int maxspeed = 2900;


    private static double map(float value) {
        return ((value + 1) / 2) * (6092) - 3046;
    }

    public void drive(float strafeX, float forwardY, float turnX, float speedMult) {
        // Flip Y because FTC gamepads push up as negative
        double y = -forwardY;
        double x = strafeX;
        double rx = turnX;

        // Calculate raw wheel ratios (with right-side motors inverted)
        double fl = y + x + rx;
        double fr = -y + x + rx;
        double bl = y - x + rx;
        double br = -y - x + rx;

        // Normalize so no wheel exceeds 1.0 (preserves direction when combining strafe + turn)
        double max = Math.max(Math.abs(fl), Math.max(Math.abs(fr), Math.max(Math.abs(bl), Math.abs(br))));
        if (max > 1.0) {
            fl /= max;
            fr /= max;
            bl /= max;
            br /= max;
        }

        // Apply your trigger slow-down multiplier and scale to max velocity
        double speedScale = (1.0 - speedMult) * maxspeed;

        frontLeft.setVelocity(fl * speedScale);
        frontRight.setVelocity(fr * speedScale);
        backLeft.setVelocity(bl * speedScale);
        backRight.setVelocity(br * speedScale);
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

    public void Init(boolean warn, HardwareMap hardwareMap, Telemetry telemetry){

        RobotLog.i("Common", "Init Starting");
        try {
            frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
            frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
            backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");
            backRight = hardwareMap.get(DcMotorEx.class, "backRight");
            flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
            intakeBrush = hardwareMap.get(DcMotorEx.class, "intakeBrush");
            intakeFoldMotor = hardwareMap.get(DcMotorEx.class, "intakeFoldMotor");
            ramp = hardwareMap.get(Servo.class, "ramp");
        } catch (Exception e) {
            RobotLog.e("Common", "Motor Init Failed with Error: " + e);
            throw new IllegalStateException("Motors failed to initialize. Traceback: " + e);
        }

        telemetry.setDisplayFormat(Telemetry.DisplayFormat.HTML);
        currentPosfl = 0;
        currentPosfr = 0;
        currentPosbl = 0;
        currentPosbr = 0;
        isIntakeUp = true;
        isRampUp = true;

        RobotLog.i("Common", "Resetting Motors");
        try {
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
        } catch (Exception e) {
            RobotLog.w("Common", "Motor reset Failed with Error: " + e);
        }

        telemetry.addData("Status", "Initialized");
        RobotLog.i("Common", "Init Complete");
        if (warn) {
            RobotLog.i("Common", "Displaying warning");
            telemetry.addLine("HEY, STUPID!!!!: ");
            telemetry.addLine("<big><b><font color='#FF1100'>MAKE SURE BRUSH IS UP</font></b></big>");
            telemetry.update();
            sleep(1000);
            telemetry.addLine("<big><b><font color='#0000FF'>ANNND MAKE SURE RAMP IS UP</font></b></big>");
        }
        telemetry.update();
    }

    public void cleanup(){
        if (!isIntakeUp) {
            intakeFold();
        }
        if (!isRampUp) {
            ramp();
        }
    }

    private void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
