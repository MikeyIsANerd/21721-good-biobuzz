package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.utils.flower;

@Autonomous(name = "BLUE - garden score", group = "Autonomous")
public class BLUEgardenScore extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75);

    private final Pose start = poseFactory.of(55, 7.75, 90);
    private final Pose forward = poseFactory.of(55.5, 25, 180);
    private final Pose toflower = poseFactory.of(23.7111, 46.5165, 180);
    private final Pose intoflower = poseFactory.of(13.4994, 47, 180);
    private final Pose back1 = poseFactory.of(34.2497, 27.375, -43.4035);
    private final Pose back2Start = poseFactory.of(34.2497, 27.375, 180);
    private final Pose back2 = poseFactory.of(55, 7.75, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, forward()),
                follow(follower, toflower()),
                lower(),
                follow(follower, intoflower()),
                follow(follower, back1()),
                raise(),
                follow(follower, back2())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    protected Command lower() {
        return instant(() -> {
            flower.down();
        });

    }
    protected Command shootPreloads() {
        return null;
    }

    protected Command raise() {
        return instant(() -> {
            flower.up();
        });
    }

    public static Command shoot() {
        return instant(() -> {
            flower.down();
        });
    }




    public Path forward() {
        return Paths.line(start, forward).linear(start, forward);
    }

    public Path toflower() {
        return Paths.line(forward, toflower).constant(toflower);
    }

    public Path intoflower() {
        return Paths.line(toflower, intoflower).constant(intoflower);
    }

    public Path back1() {
        return Paths.line(intoflower, back1).tangent();
    }

    public Path back2() {
        return Paths.line(back2Start, back2).linear(back2Start, back2);
    }
}
