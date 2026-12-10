package org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Turret {
    private final DcMotorEx turret;

    public Turret(HardwareMap hardwareMap) {
        turret = hardwareMap.get(DcMotorEx.class, "Turret");
        turret.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setPower(double power) {
        turret.setPower(power);
    }

    public void stop() {
        turret.setPower(0);
    }
}