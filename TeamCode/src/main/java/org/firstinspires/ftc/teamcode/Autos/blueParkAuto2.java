package org.firstinspires.ftc.teamcode.Autos;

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
import com.pedropathing.paths.interpolator.Interpolator;

import org.firstinspires.ftc.teamcode.autoEndPose;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Blue Park 2", group = "Autonomous")
public class blueParkAuto2 extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(79, 133, 270);
    private final Pose path1 = poseFactory.of(130, 45, 0);
    private final Pose path1Control1 = poseFactory.of(140, 120, 0);
    private final Pose path1Control2 = poseFactory.of(100, 70, 0);
    private final Pose path1Segment1Heading = poseFactory.of(130, 50, 270);
    private final Pose path1Segment2Start = poseFactory.of(130, 50, 270);
    private final Pose path1Segment2End = poseFactory.of(130, 50, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1())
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
            autoEndPose.autonomousEndPose = follower.pose();
            telemetry.addData("Auto End Pose", autoEndPose.autonomousEndPose);

            telemetry.update();
            autoEndPose.autonomousEndPose = follower.pose();
        }
    }

    public Path path1() {
        return Paths.curve(start, path1Control1, path1Control2, path1).heading(Interpolator.piecewise().until(0.1161, Interpolator.constant(path1Segment1Heading)).until(1, Interpolator.linear(path1Segment2Start, path1Segment2End)));
    }
}
