package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Autonomous(name="Auto blue")
public class autoBlue extends LinearOpMode {
    Common common = new Common();

    @Override
    public void runOpMode() throws InterruptedException {
        common.Init(true, hardwareMap, telemetry);
        waitForStart();

        common.cleanup();
    }
}
