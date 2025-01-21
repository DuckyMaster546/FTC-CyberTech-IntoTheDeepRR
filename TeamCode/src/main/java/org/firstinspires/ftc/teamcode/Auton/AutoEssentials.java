package org.firstinspires.ftc.teamcode.Auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

/*
 * This is meant to be a library!
 * Do not copy and edit the code
 * Import it in a new java class!
 *
 * DO NOT MODIFY
 */

public class AutoEssentials extends LinearOpMode {
    public DcMotorEx LF; // LeftFront Motor
    public DcMotorEx LB; // LeftBack Motor
    public DcMotorEx RF; // RightFront Motor
    public DcMotorEx RB; // RightBack Motor

    public DcMotorEx vertSlidesLeft;
    public DcMotorEx vertSlidesRight;

    public Servo scissorLeftServo;
    public Servo scissorRightServo;
    public Servo bigArmRotationLeft;
    public Servo bigArmRotationRight;
    public Servo smallArmRotation;

    public Servo outakeClaw;
    public Servo intakeClaw;
    public Servo intakeWrist;
    public Servo intakeRotationRight;
    public Servo intakeRotationLeft;

    public int tickRotation;
    public int tickAcceptance;

    int highBasketHeight = 10;
    int highBarHeight = 10;
    int lowBasketHeight = 10;
    int lowBarHeight = 10;


    public void initDrive(){
        LF = hardwareMap.get(DcMotorEx.class, "LFMotor");
        LF.setDirection(DcMotorSimple.Direction.REVERSE);
        LF.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        ((DcMotorEx) LF).setTargetPositionTolerance(tickAcceptance);

        LB = hardwareMap.get(DcMotorEx.class, "LBMotor");
        LB.setDirection(DcMotorSimple.Direction.FORWARD);
        LB.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        ((DcMotorEx) LB).setTargetPositionTolerance(tickAcceptance);

        RF = hardwareMap.get(DcMotorEx.class, "RFMotor");
        RF.setDirection(DcMotorSimple.Direction.FORWARD);
        RF.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        ((DcMotorEx) RF).setTargetPositionTolerance(tickAcceptance);

        RB = hardwareMap.get(DcMotorEx.class, "RBMotor");
        RB.setDirection(DcMotorSimple.Direction.FORWARD);
        RB.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        ((DcMotorEx) RB).setTargetPositionTolerance(tickAcceptance);
    }

    public void initSubsystems(){
        vertSlidesLeft = hardwareMap.get(DcMotorEx.class, "LLinear");
        vertSlidesLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        vertSlidesLeft.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        vertSlidesLeft.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        vertSlidesRight = hardwareMap.get(DcMotorEx.class, "RLinear");
        vertSlidesLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        vertSlidesRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        vertSlidesRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        scissorLeftServo = hardwareMap.get(Servo.class, "SLeft");
        scissorRightServo = hardwareMap.get(Servo.class, "SRight");
        bigArmRotationLeft = hardwareMap.get(Servo.class, "LBARotation");
        bigArmRotationRight = hardwareMap.get(Servo.class, "RBARotation");
        smallArmRotation = hardwareMap.get(Servo.class, "SARotation");
        outakeClaw = hardwareMap.get(Servo.class, "CWRotation");
        intakeClaw = hardwareMap.get(Servo.class, "IClaw");
        intakeWrist = hardwareMap.get(Servo.class, "IWrist");
        intakeRotationRight = hardwareMap.get(Servo.class, "RIRotation");
        intakeRotationLeft = hardwareMap.get(Servo.class, "LIRotation");

        bigArmRotationRight.setDirection(Servo.Direction.REVERSE);
        intakeRotationLeft.setDirection(Servo.Direction.REVERSE);
        intakeWrist.setDirection(Servo.Direction.REVERSE);
        scissorLeftServo.setDirection(Servo.Direction.REVERSE);

    };
    public void outakeTransferPosition(){
        bigArmRotationLeft.setPosition(0.75);
        bigArmRotationRight.setPosition(0.75);
        smallArmRotation.setPosition(0.56);
        outakeClaw.setPosition(0);
    };
    public void outakeScorePosition(){
        bigArmRotationLeft.setPosition(0.45);
        bigArmRotationRight.setPosition(0.45);
        smallArmRotation.setPosition(0);
    };
    public void transfer() {
        bigArmRotationLeft.setPosition(0.78);
        bigArmRotationRight.setPosition(0.78);
        smallArmRotation.setPosition(0.56);
//        outakeClaw.setPosition(0.33); WILL NEED TO EXPLICITY CLOSE OUTAKECLAW, THIS FUNCTION DOES NOT THAT DO THAT
    };
    public void intakeGrabPosition() {
        intakeClaw.setPosition(0);
        intakeWrist.setPosition(0.07);
        intakeRotationRight.setPosition(0);
        intakeRotationLeft.setPosition(0);
    };
    public void intakeTransferPosition() {
        intakeRotationLeft.setPosition(0.37);
        intakeRotationRight.setPosition(0.37);
        intakeWrist.setPosition(0.42);
    };
    public void openIntakeClaw() {
        intakeClaw.setPosition(0);
    };
    public void closeIntakeClaw() {
        intakeClaw.setPosition(0.33);
    };
    public void openOutakeClaw() {
        outakeClaw.setPosition(0);
    };
    public void closeOutakeClaw() {
        outakeClaw.setPosition(0.33);
    };
    public Action outakeTransferPositionAction() {
        return new InstantAction(() -> { outakeTransferPosition(); });
    };
    public Action outakeScorePositionAction() {
        return new InstantAction(() -> { outakeScorePosition(); });
    };
    public Action transferAction() {
        return new InstantAction(() -> { transfer(); });
    };
    public Action intakeGrabPositionAction() {
        return new InstantAction(() -> { intakeGrabPosition(); });
    };
    public Action intakeTransferPositionAction() {
        return new InstantAction(() -> { intakeTransferPosition(); });
    };
    public Action openIntakeClawAction() {
        return new InstantAction(() -> { openIntakeClaw(); });
    };
    public Action closeIntakeClawAction() {
        return new InstantAction(() -> { closeIntakeClaw(); });
    };
    public Action openOutakeClawAction() {
        return new InstantAction(() -> { openOutakeClaw(); });
    };
    public Action closeOutakeClawAction() {
        return new InstantAction(() -> { closeOutakeClaw(); });
    };

    public Action placeSpecimen(){
        return new InstantAction(() -> {    // -------------------------------------------------------------------------------------------------------------------------------------------------------
            vertSlidesRight.setPower(1);
        });
    };

    public Action moveSlideTopBasket(){ // --------------------------------------------------------------------------------
        return new InstantAction(() -> {
            int tolerance = 50;

            vertSlidesRight.setTargetPosition(highBasketHeight);
            vertSlidesRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
            vertSlidesRight.setPower(1);

            vertSlidesLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
            vertSlidesLeft.setPower(1);

            while (Math.abs(vertSlidesRight.getCurrentPosition() - lowBarHeight) > tolerance && opModeIsActive()) {
                telemetry.addData("Right Motor Position", vertSlidesRight.getCurrentPosition());
                telemetry.addData("Target Position", lowBarHeight);
                telemetry.update();
            };

            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    public Action moveSlideBottomBasket(){ // --------------------------------------------------------------------------------
        return new InstantAction(() -> {
            int tolerance = 50;

            vertSlidesRight.setTargetPosition(lowBasketHeight);
            vertSlidesRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
            vertSlidesRight.setPower(1);

            vertSlidesLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
            vertSlidesLeft.setPower(1);

            while (Math.abs(vertSlidesRight.getCurrentPosition() - lowBarHeight) > tolerance && opModeIsActive()) {
                telemetry.addData("Right Motor Position", vertSlidesRight.getCurrentPosition());
                telemetry.addData("Target Position", lowBarHeight);
                telemetry.update();
            };

            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    public Action moveSlideTopBar() { // --------------------------------------------------------------------------------
        return new InstantAction(() -> {
            int tolerance = 50;

            vertSlidesRight.setTargetPosition(highBarHeight);
            vertSlidesRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
            vertSlidesRight.setPower(1);

            vertSlidesLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
            vertSlidesLeft.setPower(1);

            while (Math.abs(vertSlidesRight.getCurrentPosition() - lowBarHeight) > tolerance && opModeIsActive()) {
                telemetry.addData("Right Motor Position", vertSlidesRight.getCurrentPosition());
                telemetry.addData("Target Position", lowBarHeight);
                telemetry.update();
            };

            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    public Action moveSlideBottomBar() { // --------------------------------------------------------------------------------
        return new InstantAction(() -> {
            int tolerance = 50;

            vertSlidesRight.setTargetPosition(lowBarHeight);
            vertSlidesRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
            vertSlidesRight.setPower(1);

            vertSlidesLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
            vertSlidesLeft.setPower(1);

            while (Math.abs(vertSlidesRight.getCurrentPosition() - lowBarHeight) > tolerance && opModeIsActive()) {
                telemetry.addData("Right Motor Position", vertSlidesRight.getCurrentPosition());
                telemetry.addData("Target Position", lowBarHeight);
                telemetry.update();
            };

            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    public Action moveSlideReset() { // --------------------------------------------------------------------------------
        return new InstantAction(() -> {
            int tolerance = 50;

            vertSlidesRight.setTargetPosition(0);
            vertSlidesRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
            vertSlidesRight.setPower(1);

            vertSlidesLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
            vertSlidesLeft.setPower(1);

            while (Math.abs(vertSlidesRight.getCurrentPosition() - lowBarHeight) > tolerance && opModeIsActive()) {
                telemetry.addData("Right Motor Position", vertSlidesRight.getCurrentPosition());
                telemetry.addData("Target Position", lowBarHeight);
                telemetry.update();
            };

            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    @Override
    public void runOpMode(){
    };
}
