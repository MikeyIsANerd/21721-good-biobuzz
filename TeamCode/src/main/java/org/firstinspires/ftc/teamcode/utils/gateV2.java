package org.firstinspires.ftc.teamcode.utils;

import static org.firstinspires.ftc.teamcode.utils.flowerV2.flowerRight;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class gateV2 {
    static Servo gate;

    public gateV2(HardwareMap hardwareMap) {
        gate = hardwareMap.get(Servo.class, "g");
    }
    public static void close(){
        gate.setPosition(0);

    }
    public static void open(){
        gate.setPosition(1);
    }

}
