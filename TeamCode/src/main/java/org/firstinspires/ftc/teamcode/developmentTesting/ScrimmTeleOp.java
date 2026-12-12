package org.firstinspires.ftc.teamcode.developmentTesting;

//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Drive;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Intake;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Odometry;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.uhhersSetCodes.subsystems.Turret;

@TeleOp(name="ScrimmTeleOp", group="Linear OpMode")
public class ScrimmTeleOp extends LinearOpMode {
    public void runOpMode() {
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        final boolean fieldCentric = true;
        boolean shooterState = false;

        Drive drive = new Drive(hardwareMap);
        Odometry odometry = new Odometry(hardwareMap);
        Shooter shooter = new Shooter(hardwareMap);
        Intake intake = new Intake(hardwareMap);
        Turret turret = new Turret(hardwareMap);

        final double stickDeadband = 0.05;

        waitForStart();
        odometry.start();

        while (opModeIsActive()) {
            odometry.update();
            shooter.update();

            if (gamepad1.dpad_up) odometry.resetHeading();

            double sx = gamepad1.left_stick_x;
            double sy = -gamepad1.left_stick_y;
            if (Math.hypot(sx, sy) < stickDeadband) { sx = 0; sy = 0; }
            double turn = Math.abs(gamepad1.right_stick_x) > stickDeadband ? gamepad1.right_stick_x : 0;

            if (fieldCentric) {
                drive.driveFieldCentric(sx, sy, turn, odometry.heading());
            } else {
                drive.driveRobotCentric(sx, sy, turn);
            }

            if (gamepad1.yWasPressed()) {
                shooter.spinUp();
//                shooterState = true;
            } else if (gamepad1.bWasPressed()) {
                shooter.stop();
//                shooterState = false;
            }

            if (gamepad1.left_bumper) {
                intake.run(-0.5);
            } else if (gamepad1.left_trigger > 0.05) {
                intake.run(1);
            } else {
                intake.stop();
            }

            if (gamepad1.dpad_left) {
                turret.setPower(-0.3);
            } else if (gamepad1.dpad_right) {
                turret.setPower(0.3);
            } else
            } else {
                turret.setPower(0);
            }
//            double turretInput = gamepad1.left_stick_x;
//            turret.setPower(Math.abs(turretInput) > stickDeadband ? turretInput : 0);

            telemetry.addData("Mode", fieldCentric ? "FIELD-CENTRIC" : "ROBOT-CENTRIC");
            telemetry.addData("X right (in)", odometry.x());
            telemetry.addData("Y forward (in)", odometry.y());
            telemetry.addData("Heading (deg)", odometry.headingDegrees());
            telemetry.addData("Shooter VELOCITY", shooter.getVelocity());
            telemetry.addData("TARGET shooter", Shooter.targetShooter);
//            telemetry.addData("Intake VELOCITY", intake.getVelocity());
            telemetry.update();
        }

        drive.stop();
        shooter.stop();
        intake.stop();
        turret.stop();
    }
}