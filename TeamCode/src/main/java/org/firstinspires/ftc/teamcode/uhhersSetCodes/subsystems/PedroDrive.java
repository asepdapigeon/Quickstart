package org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class PedroDrive {
    private final Follower follower;

    public PedroDrive(HardwareMap hardwareMap) {
        follower = Constants.create(hardwareMap);
    }

    public PedroDrive(Follower follower) {
        this.follower = follower;
    }

    public void startTeleopDrive() {
        follower.setPose(Pose.zero());
        follower.update();
    }

    public void driveRobotCentric(double forward, double strafe, double turn) {
        DrivePowers powers = new DrivePowers(forward, strafe, turn);
        follower.manual(powers);
        follower.update();
    }

    public void driveFieldCentric(double forward, double strafe, double turn) {
        driveFieldCentric(forward, strafe, turn, follower.pose().heading());
    }

    public void driveFieldCentric(double forward, double strafe, double turn, double heading) {
        DrivePowers powers = ManualDrive.fieldCentric(forward, strafe, turn, heading);
        follower.manual(powers);
        follower.update();
    }

    public void update() {
        follower.update();
    }

    public void stop() {
        follower.manual(DrivePowers.zero());
        follower.update();
    }

    public Follower getFollower() {
        return follower;
    }

    public Pose getPose() {
        return follower.pose();
    }

    public double heading() {
        return follower.pose().heading();
    }
}
