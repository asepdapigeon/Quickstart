package org.firstinspires.ftc.teamcode.uhhersSetCodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Turret;

@TeleOp(name="Red TeleOp", group="Linear OpMode")
public class RedTeleOp extends mainteleop {
    public RedTeleOp() {
        team = Turret.Team.RED;
        fieldCentric = true;

        // TODO: placeholder red start pose in field coordinates (inches, radians). Set to where the robot starts.
        startX = 0;
        startY = 0;
        startHeading = 0;
    }
}