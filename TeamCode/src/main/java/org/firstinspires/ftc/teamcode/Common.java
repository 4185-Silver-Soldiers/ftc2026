package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.RobotLog;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;


public class Common {

    DcMotorEx frontLeft;
    DcMotorEx frontRight;
    DcMotorEx backLeft;
    DcMotorEx backRight;
    DcMotorEx flywheel;
    DcMotorEx intakeBrush;
    DcMotorEx intakeFoldMotor;
    Servo ramp;
    IMU imu;
    Telemetry telemetry;

    int currentPosfl;
    int currentPosfr;
    int currentPosbl;
    int currentPosbr;
    boolean isIntakeUp;
    boolean isRampUp;
    boolean useIMU;
    float heading;
    YawPitchRollAngles robotOrientation;
    static final int maxVelocity = 2900;                // set maxVelocity to the maximum speed of whatever motors you happen to be using, I believe 3046 is the max speed
                                                        // of a 20:1 motor, but I couldn't find any good documentation of what the actual value is, and not for lack
                                                        // of trying so use at your own discretion. EDIT: according to recently found documentation, the max encoder velocity is
                                                        // around 2940 ticks per second, so I set it to 2900 for headroom

    // this translates the -1 to 1 values from the joysticks to the max and min speeds of the motors
    private static double map(float value) {
        return ((value + 1) / 2) * (2*maxVelocity) - maxVelocity;
    }

    // this is the main drive code for the robot, replaces both the translationalMvmt and rot functions in the previous commit
    public void drive(float joyX, float joyY, float joyX2, float speedmult) {
        float speedmultfixed = 1 - speedmult;
        joyY *= -1f
        float joyX2 = joyX * joyX;
        float joyY2 = joyY * joyY;
        double YVelocity;
        double XVelocity;
        if (useIMU) {
            float YFixed;
            float XFixed;
            float vectorDir = fastTrig.fastArctan(joyY, joyX);
            float vectorMag = (float) Math.sqrt(joyY2 + joyX2);
            heading = (float) (robotOrientation.getYaw(AngleUnit.RADIANS) * -1);
            YFixed = vectorMag * fastTrig.fastCos(heading + vectorDir);
            XFixed = vectorMag * fastTrig.fastSin(heading + vectorDir);

            double fl = YFixed + XFixed + joyX2;
            double fr = -YFixed + XFixed + joyX2;
            double bl = YFixed - XFixed + joyX2;
            double br = -YFixed - XFixed + joyX2;

            // if any of the wheel speeds exceed 1, normalize so the max is 1 and the other are scaled down by the same amount
            double max = Math.max(Math.abs(fl), Math.max(Math.abs(fr), Math.max(Math.abs(bl), Math.abs(br))));
            if (max > 1.0) {
                fl /= max;
                fr /= max;
                bl /= max;
                br /= max;
            }
        } else {
            double fl = joyY + joyX + joyX2;
            double fr = -joyY + joyX + joyX2;
            double bl = joyY - joyX + joyX2;
            double br = -joyY - joyX + joyX2;
        }

        frontLeft.setVelocity(map(fl * speedMult));
        frontRight.setVelocity(map(fr * speedMult));
        backLeft.setVelocity(map(bl * speedMult));
        backRight.setVelocity(map(br * speedMult));
    }

    // this allows resetting all the encoders during a match because sometimes they like to tweak out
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

    //im proud of this function. it allows for setting a video game-like checkpoint that the robot can return to at any point
    public void checkpoint(boolean save){
        if (save){
            currentPosfl = frontLeft.getCurrentPosition();
            currentPosfr = frontRight.getCurrentPosition();
            currentPosbl = backLeft.getCurrentPosition();
            currentPosbr = frontRight.getCurrentPosition();
        } else {
            frontLeft.setTargetPosition(currentPosfl);
            frontRight.setTargetPosition(currentPosfr);
            backLeft.setTargetPosition(currentPosbl);
            backRight.setTargetPosition(currentPosbr);
            frontLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            frontRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            backLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            backRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            frontLeft.setVelocity(2500);
            frontRight.setVelocity(2500);
            backLeft.setVelocity(2500);
            backRight.setVelocity(2500);
            while (frontLeft.isBusy() && frontRight.isBusy() && backLeft.isBusy() && backRight.isBusy()) sleep(10);
            frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }
    // Goto allows moving the robot by a number of ticks relative to its current position as opposed to an absolute
    // amount like setTargetPosition accepts
    public void Goto (int fl,  int fr, int bl, int br){
        currentPosfl = frontLeft.getCurrentPosition();
        currentPosfr = frontRight.getCurrentPosition();
        currentPosbl = backLeft.getCurrentPosition();
        currentPosbr = frontRight.getCurrentPosition();
        frontLeft.setTargetPosition(currentPosfl + fl);
        frontRight.setTargetPosition(currentPosfr + fr);
        backLeft.setTargetPosition(currentPosbl + bl);
        backRight.setTargetPosition(currentPosbr + br);
        frontLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeft.setVelocity(2500);
        frontRight.setVelocity(2500);
        backLeft.setVelocity(2500);
        backRight.setVelocity(2500);
        while (frontLeft.isBusy() && frontRight.isBusy() && backLeft.isBusy() && backRight.isBusy()) { sleep(10); }
        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // this folds the brush wheel into the robot so it fits inside 18x18x18in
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

    // folds ramp inside robot, see above
    public void ramp(){
        if (!isRampUp){
            ramp.setPosition(0);
            isRampUp = true;
        } else {
            ramp.setPosition(130);
            isRampUp = false;
        }
    }

    // initializes everything on the robot at the beginning of any opMode
    public void Init(boolean warn, boolean IMU, HardwareMap hardwareMap, Telemetry tele){
        telemetry = tele;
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
            if (IMU) {
                imu = hardwareMap.get(IMU.class, "imu");
            }
        } catch (Exception e) {
            RobotLog.e("Common", "Motor Init Failed with Error: " + e);
            throw new IllegalStateException("Hardware failed to initialize. Traceback: " + e);
        }

        telemetry.setDisplayFormat(Telemetry.DisplayFormat.HTML);
        currentPosfl = 0;
        currentPosfr = 0;
        currentPosbl = 0;
        currentPosbr = 0;
        isIntakeUp = true;
        isRampUp = true;
        useIMU = IMU;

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
            RobotLog.w("Common", "Motor reset Failed with Error: " + e + " continuing with Init");
        }
        if (IMU) {
            RevHubOrientationOnRobot orientation = new RevHubOrientationOnRobot(
                    RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                    RevHubOrientationOnRobot.UsbFacingDirection.UP
            );
            imu.initialize(new IMU.Parameters(orientation));
            robotOrientation = imu.getRobotYawPitchRollAngles();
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
    } // END OF INIT

    // this is called at the end of auto and folds the intake in so when Init is called during teleop it doesn't try
    // to move the fold motor past the hard stops of the fold mechanism
    public void cleanup(){
        if (!isIntakeUp) {
            intakeFold();
        }
        if (!isRampUp) {
            ramp();
        }
    }

    // it was a pain to import just this method from LinearOpMode so i just cut/pasted it here, now I have a local instance that just works
    private void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
