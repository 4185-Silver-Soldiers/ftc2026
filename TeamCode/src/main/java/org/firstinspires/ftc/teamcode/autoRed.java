package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Autonomous(name="Auto red")
public class autoRed extends LinearOpMode {
    Common common = new Common();

    @Override
    public void runOpMode() throws InterruptedException {
        common.Init(true, hardwareMap, telemetry);
        waitForStart();

        common.cleanup();
    }
}
