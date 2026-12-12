package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class OldTurretMechanism {
    private DcMotor Intake;
    private DcMotor Turret;
    private double ticksPerRev;

    public void init(HardwareMap hwMap) {
        Intake = hwMap.get(DcMotor.class, "Intake");
        Turret = hwMap.get(DcMotor.class, "Turret")

        Intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Turret.setMode(DcMotor.RunMode.RUN_TO_POSITION);

    }

    public void setIntakeSpeed(double intakeSpeed){
        // speed can be any value between -1 to 1
        Intake.setPower(intakeSpeed);
    }
    public void setTurretPos(double turretPos){

    }

}
