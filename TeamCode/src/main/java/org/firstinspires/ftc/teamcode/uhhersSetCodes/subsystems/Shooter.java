package org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Config
public class Shooter {
    public static double kP = 15;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 15.7;
    public static double targetShooter = 900;
    public static double hiveUntipped = 53.5;

    // TODO: placeholder aim points [x, y]. Correct these values later.
    public static double[] audienceHiveRed = {57, 60};
    public static double[] counterAudienceHiveRed = {57, 86};
    public static double[] audienceHiveBlue = {83, 60};
    public static double[] counterAudienceHiveBlue = {83, 86};

    public static double launchAngleDegrees = 69.6;
    public static double exitHeight = 15;
    public static double flywheelDiameterInches = 96 / 25.4;
    public static double ticksPerRevolution = 28;
    public static double motorGearTeeth = 36;
    public static double wheelGearTeeth = 46;
    public static double maxTicksPerSecond = 2800;

    // TODO: placeholder efficiency (1.0 = ideal). Measure it from test shots and correct it later.
    public static double efficiency = 1.0;

    private static final double GRAVITY = 386.1;

    private final DcMotorEx launcher;
    private double lastP = Double.NaN, lastI = Double.NaN, lastD = Double.NaN, lastF = Double.NaN;

    private double currentTarget = targetShooter;
    private double hiveDistance = 0;
    private boolean reachable = false;

    public Shooter(HardwareMap hardwareMap) {
        launcher = hardwareMap.get(DcMotorEx.class, "Shooter");
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher.setDirection(DcMotorSimple.Direction.FORWARD);
//        launcher.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        update();
    }

    public void update() {
        if (kP != lastP || kI != lastI || kD != lastD || kF != lastF) {
            launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(kP, kI, kD, kF));
            lastP = kP;
            lastI = kI;
            lastD = kD;
            lastF = kF;
        }
    }

    public static double[] nearestHive(double robotX, double robotY, Turret.Team team) {
        double[] a = team == Turret.Team.RED ? audienceHiveRed : audienceHiveBlue;
        double[] b = team == Turret.Team.RED ? counterAudienceHiveRed : counterAudienceHiveBlue;
        return Math.hypot(a[0] - robotX, a[1] - robotY) <= Math.hypot(b[0] - robotX, b[1] - robotY) ? a : b;
    }

    public static double distanceToNearestHive(double robotX, double robotY, Turret.Team team) {
        double[] hive = nearestHive(robotX, robotY, team);
        return Math.hypot(hive[0] - robotX, hive[1] - robotY);
    }

    public static double headingToNearestHive(double robotX, double robotY, Turret.Team team) {
        double[] hive = nearestHive(robotX, robotY, team);
        return Math.atan2(hive[1] - robotY, hive[0] - robotX);
    }

    public double ticksForDistance(double distance) {
        double theta = Math.toRadians(launchAngleDegrees);
        double heightGain = hiveUntipped - exitHeight;
        double denominator = 2 * Math.pow(Math.cos(theta), 2) * (distance * Math.tan(theta) - heightGain);
        if (denominator <= 0) return Double.NaN;

        double ballSpeed = Math.sqrt(GRAVITY * distance * distance / denominator);
        double gearRatio = motorGearTeeth / wheelGearTeeth;
        double inchesPerSecondPerTick = 0.5 * Math.PI * flywheelDiameterInches * gearRatio / ticksPerRevolution;
        return ballSpeed / (efficiency * inchesPerSecondPerTick);
    }

    public void updateTarget(double robotX, double robotY, Turret.Team team) {
        hiveDistance = distanceToNearestHive(robotX, robotY, team);
        double ticks = ticksForDistance(hiveDistance);

        if (Double.isNaN(ticks) || ticks > maxTicksPerSecond) {
            reachable = false;
            currentTarget = Double.isNaN(ticks) ? targetShooter : maxTicksPerSecond;
        } else {
            reachable = true;
            currentTarget = ticks;
        }
    }

    public void spinUp() {
        launcher.setVelocity(currentTarget);
    }

    public void stop() {
        launcher.setVelocity(0);
    }

    public double getVelocity() {
        return launcher.getVelocity();
    }

    public double getCurrentTarget() {
        return currentTarget;
    }

    public double getHiveDistance() {
        return hiveDistance;
    }

    public boolean isReachable() {
        return reachable;
    }
}