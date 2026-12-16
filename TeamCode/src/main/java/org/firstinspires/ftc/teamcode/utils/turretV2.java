package org.firstinspires.ftc.teamcode.utils;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class turretV2 {
    public static DcMotorEx turretMotor;

    public static final Pose HIVE_RED_GARDEN = new Pose(57, 55);
    public static final Pose HIVE_RED_PARK = new Pose(57, 86);
    public static final Pose HIVE_BLUE_GARDEN  = new Pose(84, 88);
    public static final Pose HIVE_BLUE_PARK = new Pose(83, 52);
    private static final double TICKS_PER_MOTOR_REV = 537.6; // 312 RPM motor
    private static final double smallGearTeeth = 64;
    private static final double turretGearTeeth = 176;
    public static final double gearRatio = turretGearTeeth / smallGearTeeth;
    public static final double TOTAL_TICKS_PER_TURRET_REV = TICKS_PER_MOTOR_REV * gearRatio;
    public PIDFCoefficients pidfCoefficients = new PIDFCoefficients(19, 0.0, 7, 0.0);

    private final turret.Alliance currentAlliance;


    public enum Alliance {
        RED,
        BLUE
    }

    public enum TargetSide {
        PARK_SIDE,
        GARDEN_SIDE
    }

    public turretV2(HardwareMap hardwareMap, turret.Alliance alliance) {
        this.currentAlliance = alliance;
        turretMotor = hardwareMap.get(DcMotorEx.class, "t");


        // Set turret motor characteristics
        turretMotor.setZeroPowerBehavior(BRAKE);
        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turretMotor.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        turretMotor.setDirection(DcMotor.Direction.FORWARD);

    }



}
