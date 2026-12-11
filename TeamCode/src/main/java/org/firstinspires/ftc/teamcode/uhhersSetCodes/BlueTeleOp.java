package org.firstinspires.ftc.teamcode.uhhersSetCodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Turret;

@TeleOp(name="Blue TeleOp", group="Linear OpMode")
public class BlueTeleOp extends mainteleop {
    public BlueTeleOp() {
        team = Turret.Team.BLUE;
        fieldCentric = true;

        // TODO: placeholder blue start pose in field coordinates (inches, radians). Set to where the robot starts.
        startX = 0;
        startY = 0;
        startHeading = 0;
    }
}