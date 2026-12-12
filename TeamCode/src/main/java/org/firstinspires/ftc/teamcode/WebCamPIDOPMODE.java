package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.mechanisms.AprilTagWebcamMechanism;
import org.firstinspires.ftc.teamcode.mechanisms.MeccanumDrivetrain;
import org.firstinspires.ftc.teamcode.mechanisms.TurretMechanism;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;


public class WebCamPIDOPMODE extends OpMode {
    private final MeccanumDrivetrain drivetrain = new MeccanumDrivetrain(); //we can use this drive function from other file

    double forward, strafe, rotate;

    private AprilTagWebcamMechanism aprilTagWebcam = new AprilTagWebcamMechanism();
    private TurretMechanism turret = new TurretMechanism();

    //AUTO UPDATE:
    double[] stepSizes = {0.1, 0.01, 0.001, 0.0001, 0.00001};

    //index to start

    int stepIndex = 2;

    @Override
    public void init(){
        aprilTagWebcam.init(hardwareMap, telemetry);
        turret.init(hardwareMap);
        drivetrain.init(hardwareMap);  //uses init hardware map from other file
        telemetry.addLine("INITIALIZED... PRESS START TO RESET YAW");
        telemetry.addLine("INITIALIZED MECHANISMS");

    }

    @Override
    public void start(){
        turret.resetTimer();
        drivetrain.resetYaw();
    }

    @Override
    public void loop(){
        if (gamepad1.y){
            drivetrain.resetYaw();
        }
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        drivetrain.driveFieldOriented(forward, strafe, rotate);

        telemetry.addData("Forward / Strafe / Rotate", "%.2f / %.2f / %.2f", forward, strafe, rotate);

        //run vision logic
        aprilTagWebcam.update();
        AprilTagDetection id20 = aprilTagWebcam.getTagBySpecificID(20);

        turret.update(id20);

        //cycles through step sizes

        if (gamepad1.bWasPressed()) {
            stepIndex = (stepIndex + 1) % stepSizes.length; //wraps
        }
        //adjust P gain
        if (gamepad1.dpadLeftWasPressed()) {
            turret.setkP(turret.getkP() - stepSizes[stepIndex]);
        }
        if (gamepad1.dpadRightWasPressed()) {
            turret.setkP(turret.getkP() + stepSizes[stepIndex]);
        }

        //adjust D gain
        if (gamepad1.dpadUpWasPressed()) {
            turret.setkD(turret.getkD() + stepSizes[stepIndex]);
        }
        if (gamepad1.dpadDownWasPressed()) {
            turret.setkD(turret.getkD() - stepSizes[stepIndex]);
        }


        if (id20 instanceof AprilTagSingleDetection) {
            AprilTagSingleDetection singleTag = (AprilTagSingleDetection) id20;
            if (singleTag.ftcPose != null) {
                telemetry.addData("Tag ID / Bearing", "%d / %.1f deg", singleTag.id, singleTag.ftcPose.bearing);
            } else {
                telemetry.addData("Tag ID", "%d (no pose)", singleTag.id);
            }
        } else if (id20 != null) {
            telemetry.addLine("Tag detected (non-single detection)");
        } else {
            telemetry.addLine("No Tag detected. Stopping");
        }
        telemetry.addLine("----------------");
        telemetry.addData("Tuning P", "%4.5f (D-Pad L/R)", turret.getkP());
        telemetry.addData("Tuning D", "%4.5f (D-Pad U/D)", turret.getkD());
        telemetry.addData("Step Size", "%4.5f (B Button)", stepSizes[stepIndex]);
        telemetry.update();

    }
    @Override
    public void stop() {
        aprilTagWebcam.stopVision();
    }
}
