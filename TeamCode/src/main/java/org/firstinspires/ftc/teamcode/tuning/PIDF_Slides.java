//package org.firstinspires.ftc.teamcode.tuning;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.arcrobotics.ftclib.controller.PIDController;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
//
//@Config
//@TeleOp
//public class PIDF_Slides extends LinearOpMode {
//
//    private PIDController controller;
//
//    public static double p = 0, i = 0, d = 0;
//    public static double f = 0;
//
//    public static double targetPosition = 0;
//
//    private final double ticks_in_degrees = 8192.0 / 360.0;
//    public DcMotorEx motorRightLinear;
//    public DcMotorEx motorLeftLinear;
//    public static double maxSpeed = 0.5;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        controller = new PIDController(p, i, d);
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
//
//        DcMotorEx motorRightLinear = hardwareMap.get(DcMotorEx.class, "RLinear");
//        DcMotorEx motorLeftLinear = hardwareMap.get(DcMotorEx.class, "LLinear");
//
//        motorLeftLinear.setDirection(DcMotorSimple.Direction.FORWARD);
//        motorRightLinear.setDirection(DcMotorSimple.Direction.REVERSE);
//
////        motorLeftLinear.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
////        motorRightLinear.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
//
//        motorRightLinear.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//        motorRightLinear.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
//
//        motorLeftLinear.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//        motorLeftLinear.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
//
//        waitForStart();
//        while (opModeIsActive()) {
//
//            controller.setPID(p, i, d);
//            int slidesPos = motorLeftLinear.getCurrentPosition();
//            double pid = controller.calculate(slidesPos, targetPosition);
//            double ff = f;
//
//            double power = pid + ff;
//
//            motorRightLinear.setPower(power);
//            motorLeftLinear.setPower(power);
//
//            telemetry.addData("pos", slidesPos);
//            telemetry.addData("target", targetPosition);
//            telemetry.update();
//        };
//    };
//};
//
