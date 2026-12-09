package org.firstinspires.ftc.teamcode.utils;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class turret {

    public static DcMotorEx turretMotor;

    public static final Pose HIVE_RED_GARDEN = new Pose(57, 55);
    public static final Pose HIVE_RED_PARK = new Pose(57, 86);
    public static final Pose HIVE_BLUE_GARDEN  = new Pose(84, 88);
    public static final Pose HIVE_BLUE_PARK = new Pose(83, 52);

    public enum Alliance {
        RED,
        BLUE
    }

    public enum TargetSide {
        AUDIENCE_SIDE,
        SCORE_SIDE
    }

    private Alliance currentAlliance = Alliance.RED;
    private TargetSide currentSide = TargetSide.AUDIENCE_SIDE;

    // Safety tracking state (false by default)
    private boolean isTracking = true;

    // Gear specs (double check tooth count at lab)
    private static final double TICKS_PER_MOTOR_REV = 537.6; // 312 RPM motor
    private static final double smallGearTeeth = 64;
    private static final double turretGearTeeth = 176;
    public static final double gearRatio = turretGearTeeth / smallGearTeeth;
    public static final double TOTAL_TICKS_PER_TURRET_REV = TICKS_PER_MOTOR_REV * gearRatio;

    // PIDF coefficients for turret positioning, tune PELASEASEAS
    public PIDFCoefficients pidfCoefficients = new PIDFCoefficients(19, 0.0, 7, 0.0);

    public turret(HardwareMap hardwareMap, Alliance alliance) {
        this.currentAlliance = alliance;
        turretMotor = hardwareMap.get(DcMotorEx.class, "t");

        // Set turret motor characteristics
        turretMotor.setZeroPowerBehavior(BRAKE);
        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turretMotor.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        turretMotor.setDirection(DcMotor.Direction.FORWARD);
    }

    public void toggleTarget(boolean pressed) {
        if (pressed) {
            currentSide = (currentSide == TargetSide.AUDIENCE_SIDE) ? TargetSide.SCORE_SIDE : TargetSide.AUDIENCE_SIDE;
        }
    }

    // hehe funny stop tracking button so my wiring doesn't kill itself
    public void toggleTracking(boolean pressed) {
        if (pressed) {
            isTracking = !isTracking;
        }
    }

    public void setTracking(boolean tracking) {
        this.isTracking = tracking;
    }

    public boolean isTracking() {
        return isTracking;
    }

    public void update(Follower follower) {
        // if (follower == null) return; UNCOMMENT LATER |||||||||||||||||||||||||||||||||||||||||||||||||||||

        // If tracking is disabled, hold centered position
        if (!isTracking) {
            turretMotor.setTargetPosition(0); // lowk may need to double chek that zero ticks is centered, but we'll see
            turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            turretMotor.setPower(0.3); // Holding power to keep it centered
            return;
        }

        Pose robotPos = follower.pose();
        double robotX = robotPos.x();
        double robotY = robotPos.y();


        double robotHeading = robotPos.heading(); // Radians

        Pose targetPose;
        if (currentAlliance == Alliance.RED) {
            targetPose = (currentSide == TargetSide.AUDIENCE_SIDE) ? HIVE_RED_GARDEN : HIVE_RED_PARK;
        } else {
            targetPose = (currentSide == TargetSide.AUDIENCE_SIDE) ? HIVE_BLUE_GARDEN : HIVE_BLUE_PARK;
        }

        double targetX = targetPose.x();
        double targetY = targetPose.y();

        double dx = targetX - robotX;
        double dy = targetY - robotY;
        double fieldAngleToTarget = Math.atan2(dy, dx);

        // Convert field-relative angle to robot-relative angle
        double robotRelativeAngle = fieldAngleToTarget - robotHeading;

        // Normalize angle to range [-pi, pi] so the turret takes the shortest path
        double normalizedAngle = Math.atan2(Math.sin(robotRelativeAngle), Math.cos(robotRelativeAngle));

        // 5. Convert robot-relative angle (radians) to turret motor encoder ticks
        double targetTicks = (normalizedAngle / (2.0 * Math.PI)) * TOTAL_TICKS_PER_TURRET_REV;

        turretMotor.setTargetPosition((int) targetTicks);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        turretMotor.setPower(0.6);
    }

    public double getAngleDegrees() {
        return (turretMotor.getCurrentPosition() / TOTAL_TICKS_PER_TURRET_REV) * 360.0;
    }
    public double getTargetDegrees() {
        return (turretMotor.getTargetPosition() / TOTAL_TICKS_PER_TURRET_REV) * 360.0;
    }

    // like never gonna use ts btw, but why not
    public double getAngleRadians() {
        return (turretMotor.getCurrentPosition() / TOTAL_TICKS_PER_TURRET_REV) * (2.0 * Math.PI);
    }

    public void telem(Telemetry telemetry) {
        telemetry.addData("Alliance", currentAlliance);
        telemetry.addData("Turret Tracking", isTracking ? "ACTIVE" : "DISABLED");
        telemetry.addData("Turret Side", currentSide);
        telemetry.addData("Turret Angle", getAngleDegrees());
        telemetry.addData("Turret Angle", getTargetDegrees());
        telemetry.addData("Turret Encoder Pos", turretMotor.getCurrentPosition());
        telemetry.addData("Turret Target Pos", turretMotor.getTargetPosition());
    }

    public TargetSide getSide() {
        return currentSide;
    }

    public Alliance getAlliance() {
        return currentAlliance;
    }

    public void setPower(double power) {
        turretMotor.setPower(power);
    }

    public void stop() {
        turretMotor.setPower(0);
    }
}
