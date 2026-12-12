//package org.firstinspires.ftc.teamcode.developmentTesting;
//
////import static org.firstinspires.ftc.teamcode.main.opmode.encoder.joinedTelemetry;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
////import com.bylazar.telemetry.JoinedTelemetry;
////import com.bylazar.telemetry.PanelsTelemetry;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//
//import org.firstinspires.ftc.robotcore.external.Telemetry;
//
//@TeleOp(name= "Misc. Test")
//@Config
//public class MiscTest extends OpMode {
//
//    private DcMotorEx launcher = null;
//    private DcMotorEx intake = null;
//    private DcMotorEx turret = null;
////    public JoinedTelemetry joinedTelemetry;
//
//    //    public static int TARGET = 1250;
//    public static double Power = 0;
//    public static double kP = 0;
//    public static double kI = 0;
//    public static double kD = 0;
//    public static double kF = 0;
//    public static double targetShooter = 1800.0;
//    public static double targetIntake = 1800.0;
//
//    @Override
//    public void init() {
//        launcher = hardwareMap.get(DcMotorEx.class, "Shooter");
//        intake = hardwareMap.get(DcMotorEx.class, "Intake");
//        turret = hardwareMap.get(DcMotorEx.class, "Turret");
//        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
////        turret.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
////        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        launcher.setDirection(DcMotorSimple.Direction.FORWARD);
//        intake.setDirection(DcMotorSimple.Direction.FORWARD);
//        turret.setDirection(DcMotorSimple.Direction.FORWARD);
//        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(kP,kI,kD,kF));
//
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
//
//
//    }
//
//    @Override
//    public void loop() {
//        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(kP,kI,kD,kF));
//        launcher.setVelocity(targetShooter);
//        intake.setPower(Power);
////        if (gamepad1.dpad_left) {
////            turret.setPower(0.5);
////        } else if (gamepad1.dpad_right){
////            turret.setPower(-0.5);
////        } else {
////            turret.setPower(0);
////        }
//        turret.setPower(gamepad1.left_stick_x);
//
//        telemetry.addData("Shooter VELOCITY", launcher.getVelocity());
//        telemetry.addData("Intake VELOCITY", intake.getVelocity());
//        telemetry.addData("TARGET shooter", targetShooter);
//        telemetry.addData("TARGET intake", Power);
//        telemetry.update();
//
//    }
//}