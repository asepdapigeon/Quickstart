package org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Turret {
    public enum Team { RED, BLUE }

    // TODO: placeholder aim points [x, y]. Correct these values later.
    public static double[] audienceHiveRed = {57, 60};
    public static double[] counterAudienceHiveRed = {57, 86};
    public static double[] audienceHiveBlue = {83, 60};
    public static double[] counterAudienceHiveBlue = {83, 86};

    public static double kP = 15;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 15.7;

    public static double ticksPerRevolution = 537.7;
    public static double motorGearTeeth = 20;
    public static double turretGearTeeth = 40;
    public static boolean reversed = false;

    private final DcMotorEx turret;

    public Turret(HardwareMap hardwareMap) {
        turret = hardwareMap.get(DcMotorEx.class, "Turret");
        turret.setDirection(reversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
        turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turret.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(kP, kI, kD, kF));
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

    private static double ticksPerRadian() {
        return ticksPerRevolution * (turretGearTeeth / motorGearTeeth) / (2 * Math.PI);
    }
}