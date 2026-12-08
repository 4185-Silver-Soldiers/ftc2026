package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class BioBuzz_Bench1 {
    private DcMotor Intake;
    private DcMotor frontLeft;
    private DcMotor backLeft;
    private DcMotor frontRight;
    private DcMotor backRight;

    private double ticksPerRev;

    public void init(HardwareMap hwMap) {
        Intake = hwMap.get(DcMotor.class, "Intake");

        frontLeft = hwMap.get(DcMotor.class, "frontLeft");
        backLeft = hwMap.get(DcMotor.class, "backLeft");
        frontRight = hwMap.get(DcMotor.class, "frontRight");
        backRight = hwMap.get(DcMotor.class, "backRight");

        Intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        ticksPerRev = Intake.getMotorType().getTicksPerRev();
    }

    public void setIntakeSpeed(double intakeSpeed){
        // speed can be any value between -1 to 1
        Intake.setPower(intakeSpeed);
    }
    public void setflSpeed(double flSpeed){
        frontLeft.setPower(flSpeed);
    }
    public void setblSpeed(double blSpeed){
        backLeft.setPower(blSpeed);
    }
    public void setfrSpeed(double frSpeed){
        frontRight.setPower(frSpeed);
    }
    public void setbrSpeed(double brSpeed){
        backRight.setPower(brSpeed);
    }


}
