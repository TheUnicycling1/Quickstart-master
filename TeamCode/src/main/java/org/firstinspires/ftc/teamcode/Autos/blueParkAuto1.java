package org.firstinspires.ftc.teamcode.Autos;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.AutoEndPose;

@Autonomous(name = "Blue Park 1", group = "Autonomous")
public class blueParkAuto1 extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();



    private final Pose start = poseFactory.of(78, 8., 90);
    private final Pose path1 = poseFactory.of(130, 20, 180);
    private final Pose path1Control1 = poseFactory.of(75.5646, 38.0044, 0);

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

            Pose curPose = follower.pose();

            telemetry.addData("x", curPose.x());
            telemetry.addData("y", curPose.y());
            telemetry.addData("heading", curPose.heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            AutoEndPose.autonomousEndPose = follower.pose();

            telemetry.addData("xEnd", AutoEndPose.autonomousEndPose.x());
            telemetry.addData("yEnd", AutoEndPose.autonomousEndPose.y());
            telemetry.addData("headingEnd", AutoEndPose.autonomousEndPose.heading());

            telemetry.update();
        }

//        AutoEndPose.autonomousEndPose = follower.pose();
//
//        telemetry.addData("xEnd", AutoEndPose.autonomousEndPose.x());
//        telemetry.addData("yEnd", AutoEndPose.autonomousEndPose.y());
//        telemetry.addData("headingEnd", AutoEndPose.autonomousEndPose.heading());

        telemetry.update();
    }

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }
}