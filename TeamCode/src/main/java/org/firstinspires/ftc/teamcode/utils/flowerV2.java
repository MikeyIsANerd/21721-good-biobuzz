package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class flowerV2 {
    static Servo flowerLeft;
    static Servo flowerRight;
    public flowerV2(HardwareMap hardwareMap) {
        flowerLeft = hardwareMap.get(Servo.class, "flowL");
        flowerRight = hardwareMap.get(Servo.class, "flowR");
    }
    public static void down(){
        flowerLeft.setPosition(0);
        flowerRight.setPosition(0);
    }
    public static void up(){
        flowerLeft.setPosition(1);
        flowerRight.setPosition(1);
    }

}
