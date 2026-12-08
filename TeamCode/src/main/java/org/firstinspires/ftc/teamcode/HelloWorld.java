package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode; //using code from the firstinspires package (OPMODE)
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp

//parents and children:
public class HelloWorld extends OpMode { //all code stays within this class

    @Override //replacing the function with our own initialization
    public void init(){
        telemetry.addData("Hello","World");
    }

    @Override
    public void loop(){

    }


}