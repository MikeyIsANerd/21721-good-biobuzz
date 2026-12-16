package org.firstinspires.ftc.teamcode.utils;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;


public class shooterV1 {
    // Launcher constants
    public int TARGET_RPM = 1160;
    public int auto_TARGET_RPM = 1135;


    // Motors and servos
    public static DcMotorEx chipMotor;
    public static Servo cPos;



    // Other variables

    public boolean isBusy;

    // timers
    private final ElapsedTime feedTimer = new ElapsedTime();
    private final ElapsedTime inToleranceTimer = new ElapsedTime();
    public int RPM_TOLERANCE = 5;
    final int RPM_IN_RANGE_TIME = 250;
    final int FEED_TIME = 2000;

    public boolean launched = false;

    private final ElapsedTime recoveryTimer = new ElapsedTime();

    // PIDF coefficients for the launcher motor, getter and setter for live tuning

    private PIDFCoefficients pidfCoefficients = new PIDFCoefficients(10, 0, 0, 16);
    public PIDFCoefficients getCoefficients() {
        return pidfCoefficients;
    }
    public void setCoefficients(PIDFCoefficients coefficients) {
        this.pidfCoefficients = coefficients;
        chipMotor.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCoefficients);
    }


    public shooterV1(HardwareMap hardwareMap) {
        // initialize hardware (drivetrain is initialized by Pedro Pathing)
        chipMotor = hardwareMap.get(DcMotorEx.class, "c");

        // Set launcher motor characteristics
        chipMotor.setZeroPowerBehavior(BRAKE);
        chipMotor.setMode(com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER);
        chipMotor.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        chipMotor.setDirection(DcMotorEx.Direction.REVERSE);


    }

    public void stop() {
        chipMotor.setPower(0);
        //passthrough.off();
    }


    public double getChipRPM() {
        return chipMotor.getVelocity();
    }
    public double RPMtoTPS(double rpm){
        //return (rpm / 60) * 28;
        return rpm;
    }



    public int getTargetRPM() {
        return TARGET_RPM;
    }

    public void upTarget() {
        TARGET_RPM += 10;
    }

    public void downTarget() {
        TARGET_RPM -= 10;
    }
    public void setSpeedTest(int t){chipMotor.setVelocity(t);}







    public void startSpeed(int vel){
        chipMotor.setVelocity(vel);
    }


    public void run(){
        chipMotor.setVelocity(RPMtoTPS(TARGET_RPM));
    }
    public void runA(){
        chipMotor.setVelocity(auto_TARGET_RPM);
    }


    public void off(){
        chipMotor.setVelocity(0);
    }

}