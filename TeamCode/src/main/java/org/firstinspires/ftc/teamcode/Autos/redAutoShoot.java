package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.Subsystems.gatesSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.shooterSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.gatesSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class redAutoShoot extends OpMode {

    private Follower follower;
    private gatesSubsystem gateServo;
    private shooterSubsystem shooter;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(87.0077, 133.8868, 90);
    private final Pose point1 = poseFactory.of(113.5691, 127.2418, 90);
    private final Pose point2Start = poseFactory.of(113.5691, 127.2418, 90);
    private final Pose point2 = poseFactory.of(128.2709, 49.8728, 180);

    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }


       private Command autoRoutine() {
        return sequential(

                instant(() -> shooter.setNVelocity(1800)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(true)),
                waitMs(3000),
                instant(() -> shooter.setNVelocity(0)),
                instant(() -> gateServo.setServoTargetPollen(false)),
                follow(follower, path1()),
                follow(follower, path2())
        );



    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);//sets the starting point of your Robot
        follower.update();

        shooter = new shooterSubsystem(hardwareMap);
        gateServo = new gatesSubsystem(hardwareMap);
    }
    @Override
    public void start() {
        schedule(autoRoutine());
    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }

    @Override
    public void stop() {
        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
    }



}
