package org.firstinspires.ftc.teamcode.Auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.MecanumDrive;

//import org.firstinspires.ftc.teamcode.tuning.PIDFMotorController;


@Autonomous(name="SampAutoEmergen", group="2ndComp", preselectTeleOp="TeleOp")
public class Auton3SampEmergen extends AutoEssentials {

    @Override
    public void runOpMode() {

        initDrive();
        initSubsystems();

        Pose2d startPose = new Pose2d(-40,-63,Math.toRadians(90));
        MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);

        //Vars and Stuff
        double dropX = -55, dropY = -55, dropAngle = Math.toRadians(45);
        double speciIncrement = 2;

        Vector2d dropVector = new Vector2d(dropX, dropY);
        Pose2d dropPose = new Pose2d(dropX, dropY, dropAngle);

        Action emergency = drive.actionBuilder(startPose)
                .strafeToLinearHeading(new Vector2d(-40, -10), Math.toRadians(90))
                .waitSeconds(2)
                .strafeToLinearHeading(new Vector2d(-47, -10), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-50, -60), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-47, -10), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-58, -10), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-58, -60), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-58, -10), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-63, -10), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-63, -60), Math.toRadians(90))

                // park
                .strafeToLinearHeading(new Vector2d(-47, -11), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(-27, -11), Math.toRadians(90))

                .build();

        Action preLoad = drive.actionBuilder(startPose)
                .afterTime(0.5, closeIntakeClawAction())

//                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))
//                .stopAndAdd(outakeScorePositionAction())
//                .strafeToLinearHeading(new Vector2d(-54, -54), Math.toRadians(45))
//                .waitSeconds(2)
//                .stopAndAdd(moveMotorsToPositionAction(40000))
////                .stopAndAdd(openOutakeClawAction())
//                .waitSeconds(1)
//                .stopAndAdd(moveMotorsToPositionAction(-20000))
//                .waitSeconds(1)
////                .stopAndAdd(grabToPreAction())
//                .afterTime(0, intakeGrabPositionAction())
//                .stopAndAdd(closeIntakeClawAction())
//                .stopAndAdd(intakeTransferPositionAction())
                .build();



        Action twoScore = drive.actionBuilder(dropPose)
                .strafeToLinearHeading(new Vector2d(-48, -40), Math.toRadians(90))
                .afterTime(0, moveMotorsToPositionDown())
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(-48, -34), Math.toRadians(90))
                .stopAndAdd(grabToPreAction(1))

//                .stopAndAdd(intakeGrabPositionAction())
//                .stopAndAdd(closeIntakeClawAction())

                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))
                .afterTime(0, transferToScoreAction(1))
                .strafeToLinearHeading(new Vector2d(-54, -54), Math.toRadians(45))
                .stopAndAdd(moveMotorsToPositionUp(20000))
                .stopAndAdd(openOutakeClawAction())
//                .afterTime(0, intakeTransferPositionAction())
//                .afterTime(1, transferAction())
//                .afterTime(1.1, closeOutakeClawAction())
//                .afterTime(1.1, openIntakeClawAction())
//                .afterTime(1.3, outakeScorePositionAction())
//                .afterTime(2, outakeTransferPositionAction())

                .strafeToLinearHeading(new Vector2d(-57, -40), Math.toRadians(90))
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(-57, -34), Math.toRadians(90))
                .stopAndAdd(grabToPreAction(1))
//                .stopAndAdd(intakeGrabPositionAction())
//                .stopAndAdd(closeIntakeClawAction())

                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))
                .afterTime(0, transferToScoreAction(1))
                .strafeToLinearHeading(new Vector2d(-54, -54), Math.toRadians(45))
                .stopAndAdd(moveMotorsToPositionUp(20000))
                .stopAndAdd(openOutakeClawAction())

//                .afterTime(0, intakeTransferPositionAction())
//                .afterTime(1, transferAction())
//                .afterTime(1.1, closeOutakeClawAction())
//                .afterTime(1.1, openIntakeClawAction())
//                .afterTime(1.3, outakeScorePositionAction())
//                .afterTime(2, outakeTransferPositionAction())

                .build();

        Action oneScore = drive.actionBuilder(dropPose)
                .strafeToLinearHeading(new Vector2d(-47, -47), Math.toRadians(135))
                .stopAndAdd(slidesOutAction())
                .stopAndAdd(grabToPreAction(1))
                .stopAndAdd(transferToScoreAction(1))

                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))
                .strafeToLinearHeading(new Vector2d(-54, -54), Math.toRadians(45))
                .stopAndAdd(moveMotorsToPositionUp(20000))
                .stopAndAdd(openOutakeClawAction())

//                .afterTime(0, intakeTransferPositionAction())
//                .afterTime(1, transferAction())
//                .afterTime(1.1, closeOutakeClawAction())
//                .afterTime(1.1, openIntakeClawAction())
//                .afterTime(1.3, outakeScorePositionAction())
//                .afterTime(2, outakeTransferPositionAction())
                .build();

        Action park = drive.actionBuilder(dropPose)
                .strafeToLinearHeading(new Vector2d(43, -59), Math.toRadians(90))
                .build();

        // Inits
        // init big arm
        scissorLeftServo.setPosition(0);
        scissorRightServo.setPosition(0.05);

        bigArmRotationLeft.setPosition(0.75);
        bigArmRotationRight.setPosition(0.75);
        smallArmRotation.setPosition(0.59); //56
        outakeClaw.setPosition(0.33);

        intakeRotationLeft.setPosition(0.39); //0.2
        intakeRotationRight.setPosition(0.2);
        intakeWrist.setPosition(0);

        telemetry.addData("encoder position", vertSlidesRight.getCurrentPosition());

        waitForStart();

//        Actions.runBlocking(new ParallelAction(updatePIDAction(), autoSequence));
        Actions.runBlocking(
            new SequentialAction(
                emergency
            )
        );

    };
};