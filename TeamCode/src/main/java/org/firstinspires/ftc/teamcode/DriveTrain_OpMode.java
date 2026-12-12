package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.OldTurretMechanism;

@TeleOp
public class DriveTrain_OpMode extends OpMode {

    OldTurretMechanism bench = new OldTurretMechanism(); //imports the bench into this code

    @Override
    public void init(){
        bench.init(hardwareMap); //use bench. stuff to access methods within the biobuzzbench mechanism

    }

    @Override
    public void loop(){
        //runs around 50x per second

        if (gamepad2.a){                // INTAKE SPIN
            bench.setIntakeSpeed(1);
        } else {
            bench.setIntakeSpeed(0);
        }
        telemetry.addData("INTAKE", gamepad2.a);


                                       // DRIVETRAIN GAMEPAD INPUTS

        double scale = 2.0;
        double upperdeadlimit = 0.1;
        double lowerdeadlimit = -0.1;

        double speedForward = -gamepad1.left_stick_y / scale; //negative because up is negative on the gamepad y

        double speedStrafe = gamepad1.left_stick_x / scale;

        double speedYaw = gamepad1.right_stick_x / scale;


                                    // RUN DRIVETRAIN
        double driveCommand = 0.0;

        double flCmd = driveCommand;
        double blCmd = driveCommand;
        double frCmd = driveCommand;
        double brCmd = driveCommand;

        if (speedForward > upperdeadlimit || speedForward < lowerdeadlimit ) { // FORWARD/BACKWARD
            blCmd += speedForward;
            flCmd += speedForward;
            brCmd += speedForward;
            frCmd += speedForward;
        }

        if (speedYaw > upperdeadlimit || speedYaw < lowerdeadlimit){         // YAW
            flCmd += speedYaw;
            blCmd += speedYaw;

            frCmd -= speedYaw;
            brCmd -= speedYaw;
        }

        if (speedStrafe > upperdeadlimit){

        }

        bench.setblSpeed(blCmd); //runs all the commands onto motors at once to simplify
        bench.setflSpeed(flCmd);
        bench.setbrSpeed(brCmd);
        bench.setfrSpeed(frCmd);




        // TELEMETRY
        telemetry.addData("Forward Speed", speedForward);
        telemetry.addData("x", gamepad1.left_stick_x);

    }
}
