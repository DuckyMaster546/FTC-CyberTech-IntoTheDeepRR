package org.firstinspires.ftc.teamcode.Auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Autonomous(name="SpeciAuto", group="2ndComp", preselectTeleOp="Teleop")
public class Auton4Speci extends AutoEssentials {

    @Override
    public void runOpMode() {

        initDrive();
        initSubsystems();

        Pose2d startPose = new Pose2d(9, -63, Math.toRadians(270));
        MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);

        //Vars and Stuff
        double dropX = 9, dropY = -33, dropAngle = Math.toRadians(270);
        double speciIncrement = 2;

        Vector2d dropVector = new Vector2d(dropX, dropY);
        Pose2d dropPose = new Pose2d(dropX, dropY, dropAngle);

        double pickupX = 35, pickupY = -57, pickupAngle = Math.toRadians(315);
        Vector2d pickupVector = new Vector2d(pickupX, pickupY);
        Pose2d pickupPose = new Pose2d(pickupX, pickupY, pickupAngle);

        Action hangPreload = drive.actionBuilder(startPose)
                .afterTime(0, outakeScorePositionAction())
                .strafeToLinearHeading(dropVector, dropAngle)
                .stopAndAdd(placeSpecimen())
                .waitSeconds(0.25)
//                .stopAndAdd(openDeposit())
                .build();

        Action push2BlocksPickup1 = drive.actionBuilder(dropPose)
//                .afterTime(0, moveSlideBottom())
//                .afterTime(1, depositTransferAction(depositTransferOut))
                .splineToLinearHeading(new Pose2d(35, -30, Math.toRadians(90)), Math.toRadians(90))
                .splineToConstantHeading(new Vector2d(46,-12.5),Math.toRadians(270))
                .strafeToConstantHeading(new Vector2d(46, -48))
                .strafeToConstantHeading(new Vector2d(48, -10))
                .splineToConstantHeading(new Vector2d(60, -15), Math.toRadians(270))
                .splineToConstantHeading(new Vector2d(60, -45), Math.toRadians(270))
                .strafeToConstantHeading(new Vector2d(36, -42.5))
                .strafeTo(pickupVector)
                .waitSeconds(0.25)
//                .stopAndAdd(closeDeposit())
                .waitSeconds(0.25)
                //             .splineToLinearHeading(pickupPose, Math.toRadians(270))
                .build();

        Action hang2 = drive.actionBuilder(pickupPose)
//                .afterTime(0, moveSlideSpeci())
                .strafeToLinearHeading(new Vector2d(dropX-speciIncrement, dropY), dropAngle)
                .stopAndAdd(placeSpecimen())
                .waitSeconds(0.25)
//                .stopAndAdd(openDeposit())
                .build();

        Action pickup2 = drive.actionBuilder(new Pose2d(dropX-speciIncrement, dropY, dropAngle))
//                .afterTime(0, moveSlideBottom())
//                .afterTime(1, depositTransferAction(depositTransferOut))
                .strafeToLinearHeading(new Vector2d(36, -53), Math.toRadians(90))
                .strafeTo(pickupVector)
                .waitSeconds(0.25)
//                .stopAndAdd(closeDeposit())
                .waitSeconds(0.25)
                .build();

        Action hang3 = drive.actionBuilder(pickupPose)
//                .afterTime(0, moveSlideSpeci())
                .strafeToLinearHeading(new Vector2d(dropX+speciIncrement, dropY), dropAngle)
                .stopAndAdd(placeSpecimen())
                .waitSeconds(0.25)
//                .stopAndAdd(openDeposit())
                .build();

        Action pickup3 = drive.actionBuilder(new Pose2d(dropX+speciIncrement, dropY, dropAngle))
//                .afterTime(0, moveSlideBottom())
//                .afterTime(1, depositTransferAction(depositTransferOut))
                .strafeToLinearHeading(new Vector2d(36, -53), Math.toRadians(90))
                .strafeTo(pickupVector)
                .waitSeconds(0.25)
//                .stopAndAdd(closeDeposit())
                .waitSeconds(0.25)
                .build();

        Action hang4 = drive.actionBuilder(pickupPose)
//                .afterTime(0, moveSlideSpeci())
                .strafeToLinearHeading(new Vector2d(dropX + speciIncrement + speciIncrement, dropY), dropAngle)
                .stopAndAdd(placeSpecimen())
                .waitSeconds(0.25)
//                .stopAndAdd(openDeposit())
                .build();

        Action park = drive.actionBuilder((new Pose2d(dropX+speciIncrement+speciIncrement, dropY, dropAngle)))
//                .afterTime(0, moveSlideBottom())
                .strafeToConstantHeading(new Vector2d(pickupX + 10, pickupY+3))
                .build();

        // INITS
        scissorRightServo.setPosition(0);
        scissorLeftServo.setPosition(0);

        bigArmRotationLeft.setPosition(0.75);
        bigArmRotationRight.setPosition(0.75);
        smallArmRotation.setPosition(0.56);
        outakeClaw.setPosition(0.33);

        intakeRotationLeft.setPosition(0.37);
        intakeRotationRight.setPosition(0.37);
        intakeWrist.setPosition(0.42);
        intakeClaw.setPosition(0);

        waitForStart();

        Actions.runBlocking(
                new SequentialAction(
                        hangPreload,
                        push2BlocksPickup1,
                        hang2,
                        pickup2,
                        hang3,
                        pickup3,
                        hang4,
                        park
                )
        );
    };
};