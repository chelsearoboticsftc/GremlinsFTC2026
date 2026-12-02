package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.repeat;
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
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class redAutoWeak extends OpMode {

    private Follower follower;
    private gatesSubsystem gateServo;
    private shooterSubsystem shooter;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(60.1489, 134.5419, 90);
    private final Pose point1 = poseFactory.of(12.2481, 141.5, 0);
    private final Pose point1Control1 = poseFactory.of(65.1197, 112.077, 0);

    public Path path1() {
        return Paths.curve(start, point1Control1, point1).linear(start, point1);
    }
       private Command autoRoutine() {
        return sequential(

               waitMs(10000),
                instant(() -> shooter.setPVelocity(1600)),
                waitMs(5000),

                instant(() -> gateServo.setServoTargetPollen(true)),
                waitMs(700),
                instant(() -> gateServo.setServoTargetPollen(false)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(true)),
                waitMs(700),
                instant(() -> gateServo.setServoTargetPollen(false)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(true)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(false)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(true)),
                waitMs(1000),
                instant(() -> gateServo.setServoTargetPollen(false)),
                waitMs(1000),

                instant(() -> shooter.setNVelocity(0)),
                instant(() -> gateServo.setServoTargetPollen(false)),
                follow(follower, path1())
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
