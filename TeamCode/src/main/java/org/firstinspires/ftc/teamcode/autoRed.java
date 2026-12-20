package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name="Auto red")
public class autoRed extends LinearOpMode {
    Common common = new Common();

    @Override
    public void runOpMode() throws InterruptedException {
        common.Init(true, true, hardwareMap, telemetry);
        waitForStart();
        common.flywheel.setPower(-1);
        sleep(3000);
        common.intakeBrush.setPower(1);
        sleep(500);
        common.intakeBrush.setPower(0);
        common.flywheel.setPower(0);
        common.Goto(100, -100, 100, -100);
        common.Goto(-3000, 3000, 3000, 3000);
        common.Goto(-3000, 3000, 3000, 3000);
        common.cleanup();
    }
}
