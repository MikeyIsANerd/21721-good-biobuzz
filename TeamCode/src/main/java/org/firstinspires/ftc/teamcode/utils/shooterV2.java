package org.firstinspires.ftc.teamcode.utils;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class shooterV2 {
    // Launcher constants
    public int TARGET_RPM = 1160;
    public int auto_TARGET_RPM = 1135;
    public int RPM_TOLERANCE = 5;
    public int RPM_IN_RANGE_TIME = 250;
    static final int FEED_TIME = 2000;
    private PIDFCoefficients pidfStuff = new PIDFCoefficients(10, 0, 0, 16);
    static DcMotorEx flywheel;
    public shooterV2(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, "fw");
        flywheel.setDirection(DcMotorEx.Direction.REVERSE);
        flywheel.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfStuff);
        flywheel.setZeroPowerBehavior(BRAKE);

    }



}
