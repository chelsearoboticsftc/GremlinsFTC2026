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
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.shooterSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.gatesSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class blueAutoStrong extends OpMode {

    private Follower follower;

    private shooterSubsystem shooter;
    private IntakeSubsystem intake;

    private gatesSubsystem gateServo;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(84.8241, 132.1398, 270);
    private final Pose point1 = poseFactory.of(122.3037, 122.2194, 270);
    private final Pose point2Start = poseFactory.of(122.3037, 122.2194, 270);
    private final Pose point2 = poseFactory.of(125.2138, 20.1752, 180);

    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }
    private Command autoRoutine() {
        return sequential(

                instant(() -> shooter.setPVelocity(1800)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(true)),
                waitMs(2000),
                instant(() -> shooter.setPVelocity(0)),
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
        intake = new IntakeSubsystem(hardwareMap);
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
