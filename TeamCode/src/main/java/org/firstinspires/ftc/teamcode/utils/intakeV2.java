package org.firstinspires.ftc.teamcode.utils;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intakeV2 {
    static DcMotorEx intake;
    public intakeV2(HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotorEx.class, "i");
        intake.setDirection(DcMotorEx.Direction.REVERSE);
        intake.setZeroPowerBehavior(BRAKE);

    }

    public static void in(double power){
        intake.setPower(power);
    }
    public static void off(){
        intake.setPower(0);
    }
    public static void setPower(double power){
        intake.setPower(power);
    }

}
