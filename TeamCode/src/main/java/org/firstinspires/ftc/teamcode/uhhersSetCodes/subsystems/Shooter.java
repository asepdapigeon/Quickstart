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
    public static double targetShooter = 900.0;

    private final DcMotorEx launcher;
    private double lastP = Double.NaN, lastI = Double.NaN, lastD = Double.NaN, lastF = Double.NaN;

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

    public void spinUp() {
        launcher.setVelocity(targetShooter);
    }

    public void stop() {
        launcher.setVelocity(0);
    }

    public double getVelocity() {
        return launcher.getVelocity();
    }
}