package org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Turret {
    public enum Team { RED, BLUE }

    // TODO: placeholder aim points [x, y]. Correct these values later.
    public static double[] audienceHiveRed = {57, 60};
    public static double[] counterAudienceHiveRed = {57, 86};
    public static double[] audienceHiveBlue = {83, 60};
    public static double[] counterAudienceHiveBlue = {83, 86};

    public static double ticksPerRevolution = 28;
    public static double motorGearTeeth = 20;
    public static double turretGearTeeth = 40;
    public static boolean reversed = false;

    // TODO: placeholder turret values. Tune kP and maxPower.
    public static double kP = 1.0;
    public static double maxPower = 0.6;
    public static double minAngle = -Math.PI;
    public static double maxAngle = Math.PI;

    private final DcMotorEx turret;
    private double targetX, targetY;

    public Turret(HardwareMap hardwareMap) {
        turret = hardwareMap.get(DcMotorEx.class, "Turret");
        turret.setDirection(reversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
        turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void setPower(double power) {
        turret.setPower(power);
    }

    public void stop() {
        turret.setPower(0);
    }

    public double getAngle() {
        return turret.getCurrentPosition() / ticksPerRadian();
    }

    public void aimAtNearest(double robotX, double robotY, double robotHeading, Team team) {
        double[] a = team == Team.RED ? audienceHiveRed : audienceHiveBlue;
        double[] b = team == Team.RED ? counterAudienceHiveRed : counterAudienceHiveBlue;
        double[] target = distance(robotX, robotY, a) <= distance(robotX, robotY, b) ? a : b;
        aimAt(robotX, robotY, robotHeading, target[0], target[1]);
    }

    public void aimAt(double robotX, double robotY, double robotHeading, double tx, double ty) {
        targetX = tx;
        targetY = ty;

        double fieldAngle = Math.atan2(ty - robotY, tx - robotX);
        double desired = wrap(fieldAngle - robotHeading);
        desired = Math.max(minAngle, Math.min(maxAngle, desired));

        double error = desired - getAngle();
        double power = kP * error;
        turret.setPower(Math.max(-maxPower, Math.min(maxPower, power)));
    }

    public double getTargetX() {
        return targetX;
    }

    public double getTargetY() {
        return targetY;
    }

    private static double ticksPerRadian() {
        return ticksPerRevolution * (turretGearTeeth / motorGearTeeth) / (2 * Math.PI);
    }

    private static double distance(double x, double y, double[] p) {
        return Math.hypot(p[0] - x, p[1] - y);
    }

    private static double wrap(double angle) {
        return Math.atan2(Math.sin(angle), Math.cos(angle));
    }
}