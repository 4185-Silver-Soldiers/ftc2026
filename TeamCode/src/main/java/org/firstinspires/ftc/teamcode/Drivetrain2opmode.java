package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.mechanisms.MeccanumDrivetrain;

@TeleOp(name = "CLEAN FIELD ORIENTED")
public class Drivetrain2opmode extends OpMode {

    private final MeccanumDrivetrain drivetrain = new MeccanumDrivetrain(); //we can use this drive function from other file

    double forward, strafe, rotate;

    @Override
    public void init(){
        drivetrain.init(hardwareMap);  //uses init hardware map from other file
        telemetry.addLine("INITIALIZED... PRESS START TO RESET YAW");
        telemetry.update();
    }

    @Override
    public void start(){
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
        telemetry.update();
    }
}
