package org.firstinspires.ftc.teamcode.Auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import org.firstinspires.ftc.teamcode.tuning.PIDFMotorController;
import androidx.annotation.NonNull;
import com.qualcomm.robotcore.hardware.HardwareMap;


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

    public static int highBasketHeight = 20000;
    public static int highBarHeight = 20000;
    public static int lowBasketHeight = 20000;
    public static int lowBarHeight = 20000;

    private PIDController controller;

    public static double p = 0, i = 0, d = 0;
    public static double f = 0;

    public static double targetPosition = 0.0;

    private final double ticks_in_degrees = 8192.0 / 360.0;

    boolean sequenceActiveGP = false;  // To track if the sequence is running
    long actionStartTimeGP = 0;
    int stepGP = 0;

    boolean sequenceActiveTS = false;  // To track if the sequence is running
    long actionStartTimeTS = 0;
    int stepTS = 0;

    public int downinitialRightPos;
    public int downinitialLeftPos;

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
        controller = new PIDController(p, i, d);

        vertSlidesLeft = hardwareMap.get(DcMotorEx.class, "LLinear");
        vertSlidesLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        vertSlidesLeft.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
//        vertSlidesLeft.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//        vertSlidesLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        vertSlidesRight = hardwareMap.get(DcMotorEx.class, "RLinear");
        vertSlidesRight.setDirection(DcMotorSimple.Direction.REVERSE);
        vertSlidesRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        vertSlidesRight.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//        vertSlidesRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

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

        int downinitialRightPos = vertSlidesRight.getCurrentPosition();
        int downinitialLeftPos = vertSlidesLeft.getCurrentPosition();
    };

    public void outakeTransferPosition(){
        bigArmRotationLeft.setPosition(0.75);
        bigArmRotationRight.setPosition(0.75);
        smallArmRotation.setPosition(0.59);
        outakeClaw.setPosition(0);
    };

    public void outakeScorePosition(){
        bigArmRotationLeft.setPosition(0.45);
        bigArmRotationRight.setPosition(0.45);
        smallArmRotation.setPosition(0);
    };

    public void transfer() {
        bigArmRotationLeft.setPosition(0.8); //78
        bigArmRotationRight.setPosition(0.8);
        smallArmRotation.setPosition(0.59); // 0.56
//        outakeClaw.setPosition(0.33); WILL NEED TO EXPLICITY CLOSE OUTAKECLAW, THIS FUNCTION DOES NOT THAT DO THAT
    };

    public void intakeGrabPosition() {
        intakeClaw.setPosition(0);
        intakeWrist.setPosition(0.07);
        intakeRotationRight.setPosition(0);
        intakeRotationLeft.setPosition(0.19);
    };

    public void intakeTransferPosition() {
        scissorRightServo.setPosition(0.05);
        scissorLeftServo.setPosition(0);
        intakeRotationLeft.setPosition(0.56);
        intakeRotationRight.setPosition(0.37);
        intakeWrist.setPosition(0.38);
    };

    public void intakePrescore() {
        intakeRotationLeft.setPosition(0.39);
        intakeRotationRight.setPosition(0.2);
        intakeWrist.setPosition(0);
    };

    public void slidesOut() {
        scissorLeftServo.setPosition(0.3); // 0.28
        scissorRightServo.setPosition(0.35); // 0.28
        intakeWrist.setPosition(0);
        intakeRotationLeft.setPosition(0.39);
        intakeRotationRight.setPosition(0.2);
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
    public Action slidesOutAction() {
        return new SequentialAction(
                (packet) -> {
                    slidesOut();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action intakePrescoreAction() {
        return new SequentialAction(
                (packet) -> {
                    intakePrescore();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action outakeTransferPositionAction() {
        return new SequentialAction(
                (packet) -> {
                    outakeTransferPosition();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action outakeScorePositionAction() {
        return new SequentialAction(
                (packet) -> {
                    outakeScorePosition();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action transferAction() {
        return new SequentialAction(
                (packet) -> {
                    transfer();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action intakeGrabPositionAction() {
        return new SequentialAction(
                (packet) -> {
                    intakeGrabPosition();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action intakeTransferPositionAction() {
        return new SequentialAction(
                (packet) -> {
                    intakeTransferPosition();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action openIntakeClawAction() {
        return new SequentialAction(
                (packet) -> {
                    openIntakeClaw();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action closeIntakeClawAction() {
        return new SequentialAction(
                (packet) -> {
                    closeIntakeClaw();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action openOutakeClawAction() {
        return new SequentialAction(
                (packet) -> {
                    openOutakeClaw();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };
    public Action closeOutakeClawAction() {
        return new SequentialAction(
                (packet) -> {
                    closeOutakeClaw();
                    return false; // This return is for the lambda, not the method itself
                },
                new SleepAction(1)
        );
    };

    public Action moveMotorsToPositionUp(int ticks) {
        return new InstantAction(() -> {
            int tolerance = 100; // Adjust this value based on your setup

            // Save the initial motor positions
            int initialRightPos = vertSlidesRight.getCurrentPosition();
            int initialLeftPos = vertSlidesLeft.getCurrentPosition();

            // Calculate target positions
            int targetRightPos = initialRightPos + ticks;
            int targetLeftPos = initialLeftPos + ticks;

            // Move the linear motors back to their initial positions
            while (opModeIsActive()) { // Loop while the opMode is active
                // Determine direction for each motor
//                double rightPower = (vertSlidesRight.getCurrentPosition() < targetRightPos) ? 0.7 : -0.7;
                double leftPower = (vertSlidesLeft.getCurrentPosition() < targetLeftPos) ? 0.4 : -0.4;

                // Check if motors are within the tolerance range of initial positions
//                boolean rightInPosition = Math.abs(vertSlidesRight.getCurrentPosition() - targetRightPos) <= tolerance;
                boolean leftInPosition = Math.abs(vertSlidesLeft.getCurrentPosition() - targetLeftPos) <= tolerance;

                // Stop motors if they are in position
                if (leftInPosition) {
                    leftPower = 0;
                }

                // Set power to motors
                vertSlidesRight.setPower(-leftPower);
                vertSlidesLeft.setPower(-leftPower);

                // Break the loop if both motors are in position
                if (leftInPosition) {
                    break;
                };
            };
            // Stop motors after breaking out of the loop
            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    public Action moveMotorsToPositionDown() {
        return new InstantAction(() -> {
            int tolerance = 100; // Adjust this value based on your setup

            // Move the linear motors back to their initial positions
            while (opModeIsActive()) { // Loop while the opMode is active
                // Determine direction for each motor
//                double rightPower = (vertSlidesRight.getCurrentPosition() < downinitialRightPos) ? 0.3 : -0.3;
                double leftPower = (vertSlidesLeft.getCurrentPosition() < downinitialLeftPos) ? 0.5 : -0.5;

                // Check if motors are within the tolerance range of initial positions
//                boolean rightInPosition = Math.abs(vertSlidesRight.getCurrentPosition() - downinitialRightPos) <= tolerance;
                boolean leftInPosition = Math.abs(vertSlidesLeft.getCurrentPosition() - downinitialLeftPos) <= tolerance;

                // Stop motors if they are in position
                if (leftInPosition) {
                    leftPower = 0;
                }

                // Set power to motors
                vertSlidesRight.setPower(-leftPower);
                vertSlidesLeft.setPower(-leftPower);

                // Break the loop if both motors are in position
                if (leftInPosition) {
                    break;
                };
            };
            // Stop motors after breaking out of the loop
            vertSlidesRight.setPower(0);
            vertSlidesLeft.setPower(0);
        });
    };

    public Action transferToScoreAction(int num) {
            if (num == 1) {
                return new SequentialAction(
                        (packet) -> {
                            scissorRightServo.setPosition(0.05);
                            scissorLeftServo.setPosition(0);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 2) {
                return new SequentialAction(
                        (packet) -> {
                            intakeRotationLeft.setPosition(0.56);
                            intakeRotationRight.setPosition(0.37);
                            intakeWrist.setPosition(0.38); // 42
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 3) {
                return new SequentialAction(
                        (packet) -> {
                            bigArmRotationLeft.setPosition(0.8); //78
                            bigArmRotationRight.setPosition(0.8);
                            smallArmRotation.setPosition(0.59); // 0.56
                            outakeClaw.setPosition(0.33);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 4) {
                return new SequentialAction(
                        (packet) -> {
                            intakeClaw.setPosition(0);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 5) {
                return new SequentialAction(
                        (packet) -> {
                            bigArmRotationLeft.setPosition(0.45);
                            bigArmRotationRight.setPosition(0.45);
                            smallArmRotation.setPosition(0);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else {
                return null;
            }
    };

    public Action grabToPreAction(int num) {
            if (num == 1) {
                return new SequentialAction(
                        (packet) -> {
                            intakeClaw.setPosition(0);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 2) {
                return new SequentialAction(
                        (packet) -> {
                            intakeClaw.setPosition(0);
                            intakeWrist.setPosition(0.07);
                            intakeRotationLeft.setPosition(0.19);
                            intakeRotationRight.setPosition(0);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 3) {
                return new SequentialAction(
                        (packet) -> {
                            intakeClaw.setPosition(0.33);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else if (num == 4) {
                return new SequentialAction(
                        (packet) -> {
                            intakeRotationLeft.setPosition(0.39);
                            intakeRotationRight.setPosition(0.2);
                            intakeWrist.setPosition(0);
                            return false; // This return is for the lambda, not the method itself
                        },
                        new SleepAction(1)
                );
            } else {
                return null;
            }
    };

    @Override
    public void runOpMode() {
    };
};


