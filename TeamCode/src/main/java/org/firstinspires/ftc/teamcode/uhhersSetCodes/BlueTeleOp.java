package org.firstinspires.ftc.teamcode.uhhersSetCodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Turret;

@TeleOp(name="Blue TeleOp", group="Linear OpMode")
public class BlueTeleOp extends mainteleop {
    public BlueTeleOp() {
        team = Turret.Team.BLUE;
        fieldCentric = true;

        startX = 55.6;
        startY = 9.1;

        // TODO: placeholder start heading in radians. Set to the way the robot faces at the start.
        startHeading = 0;
    }
}