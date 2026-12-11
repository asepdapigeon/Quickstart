package org.firstinspires.ftc.teamcode.uhhersSetCodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Drive;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Intake;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Odometry;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Turret;

@TeleOp(name="uhhersOP", group="Linear OpMode")
public class mainteleop extends LinearOpMode {
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        final boolean fieldCentric = true;
        final Turret.Team team = Turret.Team.RED;

        // TODO: placeholder start pose in field coordinates (inches, radians). Set to where the robot starts.
        final double startX = 0;
        final double startY = 0;
        final double startHeading = 0;

        Drive drive = new Drive(hardwareMap);
        Odometry odometry = new Odometry(hardwareMap);
        Shooter shooter = new Shooter(hardwareMap);
        Intake intake = new Intake(hardwareMap);
        Turret turret = new Turret(hardwareMap);

        final double stickDeadband = 0.05;

        waitForStart();
        odometry.start(startX, startY, startHeading);

        while (opModeIsActive()) {
            odometry.update();
            shooter.update();

            if (gamepad1.options) odometry.resetHeading(startHeading);

            double sx = gamepad1.left_stick_x;
            double sy = -gamepad1.left_stick_y;
            if (Math.hypot(sx, sy) < stickDeadband) { sx = 0; sy = 0; }
            double turn = Math.abs(gamepad1.right_stick_x) > stickDeadband ? gamepad1.right_stick_x : 0;

            if (fieldCentric) {
                drive.driveFieldCentric(sx, sy, turn, odometry.heading());
            } else {
                drive.driveRobotCentric(sx, sy, turn);
            }

            if (gamepad2.right_trigger > 0.5) {
                shooter.spinUp();
            } else {
                shooter.stop();
            }

            if (gamepad2.left_bumper) {
                intake.run(-1);
            } else if (gamepad2.left_trigger > 0.05) {
                intake.run(gamepad2.left_trigger);
            } else {
                intake.stop();
            }

            boolean aiming = gamepad2.right_bumper;
            if (aiming) {
                turret.aimAtNearest(odometry.fieldX(), odometry.fieldY(), odometry.heading(), team);
            } else {
                double turretInput = gamepad2.left_stick_x;
                turret.setPower(Math.abs(turretInput) > stickDeadband ? turretInput : 0);
            }

            telemetry.addData("Mode", fieldCentric ? "FIELD-CENTRIC" : "ROBOT-CENTRIC");
            telemetry.addData("Team", team);
            telemetry.addData("X right (in)", odometry.x());
            telemetry.addData("Y forward (in)", odometry.y());
            telemetry.addData("Heading (deg)", odometry.headingDegrees());
            telemetry.addData("Turret AIMING", aiming);
            telemetry.addData("Turret angle (deg)", Math.toDegrees(turret.getAngle()));
            telemetry.addData("Aim target X", turret.getTargetX());
            telemetry.addData("Aim target Y", turret.getTargetY());
            telemetry.addData("Shooter VELOCITY", shooter.getVelocity());
            telemetry.addData("TARGET shooter", Shooter.targetShooter);
            telemetry.addData("Intake VELOCITY", intake.getVelocity());
            telemetry.update();
        }

        drive.stop();
        shooter.stop();
        intake.stop();
        turret.stop();
    }
}