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

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.shooter;
import org.firstinspires.ftc.teamcode.Subsystems.feeder;

@Autonomous(name = "Auto Shoot Test", group = "Autonomous")
public class autoShootTest extends LinearOpMode {

    shooter shooter = new shooter(hardwareMap);
    feeder feeder = new feeder(hardwareMap);
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 9, 90);
    private final Pose path1 = poseFactory.of(56, 9.1, 90);
    private final Pose point2 = poseFactory.of(9.8242, 15.6068, -90);
    private final Pose point2Control1 = poseFactory.of(33.1872, 59.1215, 0);
    private final Pose point2Control2 = poseFactory.of(7.082, 31.3182, 0);
    private final Pose point2Segment1Heading = poseFactory.of(9.8242, 15.6068, 90);
    private final Pose point2Segment2Start = poseFactory.of(9.8242, 15.6068, 90);
    private final Pose point2Segment2End = poseFactory.of(9.8242, 15.6068, 270);
    private final Pose point2Segment3Heading = poseFactory.of(9.8242, 15.6068, 270);
    private final Pose point3 = poseFactory.of(58.0985, 8.6442, 90);
    private final Pose point3Control1 = poseFactory.of(14.7437, 27.7703, 0);
    private final Pose point3Control2 = poseFactory.of(58.2109, 27.056, 0);
    private final Pose point3Segment1Heading = poseFactory.of(58.0985, 8.6442, 270);
    private final Pose point3Segment2Start = poseFactory.of(58.0985, 8.6442, 270);
    private final Pose point3Segment2End = poseFactory.of(58.0985, 8.6442, 90);
    private final Pose point4 = poseFactory.of(17.5359, 47.8411, 180);
    private final Pose point4Segment1Heading = poseFactory.of(17.5359, 47.8411, 90);
    private final Pose point4Segment2Start = poseFactory.of(17.5359, 47.8411, 90);
    private final Pose point4Segment2End = poseFactory.of(17.5359, 47.8411, 180);
    private final Pose point5 = poseFactory.of(56.5755, 9.3086, 90);
    private final Pose point5Control1 = poseFactory.of(49.7951, 37.2035, 0);
    private final Pose point5Segment1Heading = poseFactory.of(56.5755, 9.3086, 180);
    private final Pose point5Segment2Start = poseFactory.of(56.5755, 9.3086, 180);
    private final Pose point5Segment2End = poseFactory.of(56.5755, 9.3086, 90);
    private final Pose point6 = poseFactory.of(11.8417, 93.8427, 90);
    private final Pose point6Control1 = poseFactory.of(24.3311, 41.1518, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                shooter.outtakeAuto(),
                feeder.feedForwardAuto(),
                waitMs(4000),
                feeder.stopMotorAuto(),
                shooter.stopMotorAuto(),
                follow(follower, path2())
                /*
                waitMs(500),
                follow(follower, path3()),
                waitMs(4000),
                follow(follower, path4()),
                waitMs(1500),
                follow(follower, path5()),
                waitMs(4000),
                follow(follower, path6())

                 */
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

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2Control2, point2).heading(Interpolator.piecewise().until(0.1615, Interpolator.constant(point2Segment1Heading)).until(0.6404, Interpolator.linear(point2Segment2Start, point2Segment2End)).until(1, Interpolator.constant(point2Segment3Heading)));
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3Control2, point3).heading(Interpolator.piecewise().until(0.2347, Interpolator.constant(point3Segment1Heading)).until(1, Interpolator.linear(point3Segment2Start, point3Segment2End)));
    }

    public Path path4() {
        return Paths.line(point3, point4).heading(Interpolator.piecewise().until(0.2822, Interpolator.constant(point4Segment1Heading)).until(1, Interpolator.linear(point4Segment2Start, point4Segment2End)));
    }

    public Path path5() {
        return Paths.curve(point4, point5Control1, point5).heading(Interpolator.piecewise().until(0.2374, Interpolator.constant(point5Segment1Heading)).until(1, Interpolator.linear(point5Segment2Start, point5Segment2End)));
    }

    public Path path6() {
        return Paths.curve(point5, point6Control1, point6).constant(point6);
    }
}
