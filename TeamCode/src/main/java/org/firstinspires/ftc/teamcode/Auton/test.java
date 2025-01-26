package org.firstinspires.ftc.teamcode.Auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.MecanumDrive;

//import org.firstinspires.ftc.teamcode.tuning.PIDFMotorController;


@Autonomous (name="test", group="2ndComp", preselectTeleOp="TeleOp")
public class test extends AutoEssentials {

    @Override
    public void runOpMode() {

        initDrive();
        initSubsystems();

        Pose2d startPose = new Pose2d(27,-62,Math.toRadians(90));
        MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);

        //Vars and Stuff
        double dropX = -55, dropY = -55, dropAngle = Math.toRadians(45);
        double speciIncrement = 2;

        Vector2d dropVector = new Vector2d(dropX, dropY);
        Pose2d dropPose = new Pose2d(dropX, dropY, dropAngle);

        Action emergency = drive.actionBuilder(startPose)
//                .strafeToLinearHeading(new Vector2d(35, -30), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(35, -13), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(46, -13), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(46, -60), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(46, -13), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(57, -13), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(57, -60), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(57, -13), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(63.5, -13), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(63.5, -60), Math.toRadians(90))
//
//                .strafeToLinearHeading(new Vector2d(47, -11), Math.toRadians(90))
//                .strafeToLinearHeading(new Vector2d(27, -11), Math.toRadians(90))
//                .afterTime(2, testCase())
                .afterTime(1, moveMotorsToPositionUp(1000))
//                .afterTime(4, moveMotorsToPositionDown())
//                .afterTime(5, intakeGrabPositionAction())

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