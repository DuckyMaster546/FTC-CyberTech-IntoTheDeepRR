package org.firstinspires.ftc.teamcode.Auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.MecanumDrive;

//import org.firstinspires.ftc.teamcode.tuning.PIDFMotorController;

@Autonomous(name="AutonSampPrayToAllah", group="2ndComp", preselectTeleOp="TeleOp")
public class AutonSamp extends AutoEssentials {

    @Override
    public void runOpMode() {

        initDrive();
        initSubsystems();

        Pose2d startPose = new Pose2d(-40,-64,Math.toRadians(0));
        MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);

        //Vars and Stuff
        double dropX = -54, dropY = -54, dropAngle = Math.toRadians(45);
        double speciIncrement = 2;

        Vector2d dropVector = new Vector2d(dropX, dropY);
        Pose2d dropPose = new Pose2d(dropX, dropY, dropAngle);

        Action preLoad = drive.actionBuilder(startPose)
                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))
                .afterTime(0, outakeScorePositionAction())
                .afterTime(0.5, moveMotorsToPositionUp(9000))
                .waitSeconds(2)
                .strafeToLinearHeading(new Vector2d(-55, -55), Math.toRadians(45))
                .afterTime(1.5, openOutakeClawAction())
                .afterTime(2.5, outakeTransferPositionAction())
                .afterTime(4, moveMotorsToPositionDown())
                .build();

        Action twoScore = drive.actionBuilder(dropPose)
                .strafeToLinearHeading(new Vector2d(-48, -40), Math.toRadians(90))
                .afterTime(0, outakeTransferPositionAction())
                .waitSeconds(0.3)
                .strafeToLinearHeading(new Vector2d(-48, -34), Math.toRadians(90))

                .stopAndAdd(grabToPreAction(1))
                .stopAndAdd(grabToPreAction(2))
                .stopAndAdd(grabToPreAction(3))
                .stopAndAdd(grabToPreAction(4))

                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))

                .afterTime(0, transferToScoreAction(1))
                .afterTime(0, transferToScoreAction(2))
                .afterTime(0.6, transferToScoreAction(3))
                .afterTime(0.9, transferToScoreAction(4))
                .afterTime(0.9, transferToScoreAction(5))

                .strafeToLinearHeading(new Vector2d(-54, -54), Math.toRadians(45))

                .stopAndAdd(moveMotorsToPositionUp(20000))
                .stopAndAdd(openOutakeClawAction())
                .stopAndAdd(outakeTransferPositionAction())
                .stopAndAdd(moveMotorsToPositionDown())

                .strafeToLinearHeading(new Vector2d(-57, -40), Math.toRadians(90))
                .waitSeconds(0.3)
                .strafeToLinearHeading(new Vector2d(-57, -34), Math.toRadians(90))

                .stopAndAdd(grabToPreAction(1))
                .stopAndAdd(grabToPreAction(2))
                .stopAndAdd(grabToPreAction(3))
                .stopAndAdd(grabToPreAction(4))

                .strafeToLinearHeading(new Vector2d(-53, -53), Math.toRadians(45))

                .afterTime(0, transferToScoreAction(1))
                .afterTime(0, transferToScoreAction(2))
                .afterTime(0.6, transferToScoreAction(3))
                .afterTime(0.9, transferToScoreAction(4))
                .afterTime(0.9, transferToScoreAction(5))

                .strafeToLinearHeading(new Vector2d(-54, -54), Math.toRadians(45))

                .stopAndAdd(moveMotorsToPositionUp(20000))
                .stopAndAdd(openOutakeClawAction())
                .stopAndAdd(outakeTransferPositionAction())
                .stopAndAdd(moveMotorsToPositionDown())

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
                        preLoad
                )
        );

    };
};