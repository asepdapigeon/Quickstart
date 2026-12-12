package org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Config
public class Intake {
    public static double power = 0;
    public static double targetIntake = 1800.0;

    private final DcMotor intake;

    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotor.class, "Intake");
        intake.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void run() {
        intake.setPower(power);
    }

    public void run(double p) {
        intake.setPower(p);
    }

    public void stop() {
        intake.setPower(0);
    }

//    public double getVelocity() {
//        return intake.getVelocity();
//    }
}