package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class flower {
    static Servo fServo;

    public flower(HardwareMap hardwareMap) {
        fServo = hardwareMap.get(Servo.class, "fs");


    }

    public static void down(){
        fServo.setPosition(0);
    }

    public static void up(){
        fServo.setPosition(1);
    }
}
