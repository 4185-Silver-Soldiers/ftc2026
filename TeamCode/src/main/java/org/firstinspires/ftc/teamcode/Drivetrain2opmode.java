package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.MeccanumDrivetrain;

@TeleOp
public class Drivetrain2opmode extends OpMode {

    MeccanumDrivetrain drive = new MeccanumDrivetrain(); //we can use this drive function from other file

    double forward, strafe, rotate;

    @Override
    public void init(){
        drive.init(hardwareMap);  //uses init hardware map from other file
    }


    @Override
    public void loop(){
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        drive.driveFieldOriented(forward, strafe, rotate);

    }
}
