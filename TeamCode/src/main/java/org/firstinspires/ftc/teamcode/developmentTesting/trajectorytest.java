package org.firstinspires.ftc.teamcode.developmentTesting;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Shooter;

@TeleOp(name = "trajectoryTest")
public class trajectorytest extends OpMode {
    private DcMotor shooter = null;

    @Override
    public void init() {
        shooter = hardwareMap.get(DcMotor.class, "Shooter");


    }

    @Override
    public void loop() {
        shooter.setPower(1);

    }
}
