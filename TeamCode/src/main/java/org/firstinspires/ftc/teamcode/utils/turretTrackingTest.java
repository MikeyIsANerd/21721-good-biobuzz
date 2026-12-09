package org.firstinspires.ftc.teamcode.utils;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "Turret Tracking Test", group = "Test")
public class turretTrackingTest extends LinearOpMode {

    private final ElapsedTime runtime = new ElapsedTime();
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;
    Follower follower;

    @Override
    public void runOpMode() {
        // Initialize drivetrain motors
        frontLeftDrive = hardwareMap.get(DcMotor.class, "fl");
        backLeftDrive = hardwareMap.get(DcMotor.class, "bl");
        frontRightDrive = hardwareMap.get(DcMotor.class, "fr");
        backRightDrive = hardwareMap.get(DcMotor.class, "br");

        frontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        backLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

        // Initialize Pedro Pathing Follower & Turret
        follower = Constants.create(hardwareMap);
        turret myTurret = new turret(hardwareMap, turret.Alliance.RED);
        Pose startPose = new Pose(8, 8, 90);

        // START ON RED GARDEN CORNER


        // ||||||||||||||||||||||||||||||||||||||||    UNCOMMENT LATER |||||||||||||||||||||||||||||||||||||||||||||||||||||
       // if (follower != null) {
        follower.setPose(startPose);
        //}

        telemetry.addData("Status", "Initialized. Press START.");
        telemetry.update();

        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {

            // |||||||||||||||||||||||||||||||||  UNCOMMENT LATER |||||||||||||||||||||||||||||||||||||||||||||||||||||
            //if (follower != null) {
            follower.update();
            //}


            double axial   = -gamepad1.left_stick_y;
            double lateral =  gamepad1.left_stick_x;
            double yaw     =  gamepad1.right_stick_x;

            double frontLeftPower  = axial - lateral - yaw;
            double frontRightPower = axial + lateral + yaw;
            double backLeftPower   = axial + lateral - yaw;
            double backRightPower  = axial - lateral + yaw;

            double max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
            max = Math.max(max, Math.abs(backLeftPower));
            max = Math.max(max, Math.abs(backRightPower));

            if (max > 1.0) {
                frontLeftPower  /= max;
                frontRightPower /= max;
                backLeftPower   /= max;
                backRightPower  /= max;
            }

            frontLeftDrive.setPower(frontLeftPower * 0.8);
            frontRightDrive.setPower(frontRightPower * 0.8);
            backLeftDrive.setPower(backLeftPower * 0.8);
            backRightDrive.setPower(backRightPower * 0.8);



            // Turret Controls & Tracking
            myTurret.toggleTarget(gamepad1.aWasPressed());
            myTurret.toggleTracking(gamepad1.bWasPressed());

            // Update turret tracking with PP pose\

            // |||||||||||||||||||||||||||||UNCOMMENT LATER |||||||||||||||||||||||||||||||||||||||||||||||||||||
            //if (follower != null) {
            myTurret.update(follower);
            //}

            telemetry.addData("Status", "Run Time: " + runtime.toString());
            //if (follower != null) {
                telemetry.addData("Robot X", follower.pose().x());
                telemetry.addData("Robot Y", follower.pose().y());
                telemetry.addData("Robot Heading (deg)", Math.toDegrees(follower.pose().heading()));
            //}
            myTurret.telem(telemetry);
            telemetry.update();
        }
    }
}
