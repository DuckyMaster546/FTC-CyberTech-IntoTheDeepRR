package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class MeepMeepTesting4Speci {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(50, 50, Math.toRadians(180), Math.toRadians(180), 12.6)
                .setDimensions(12.6, 15.75)
                .build();

        Pose2d startPose = new Pose2d(9,-63,Math.toRadians(270));
        double speciY = -33;

        myBot.runAction(myBot.getDrive().actionBuilder(startPose)
                // 4 SPECIMEN Auton

                // Preload + 2 Push
                .strafeToLinearHeading(new Vector2d(9, speciY), Math.toRadians(270))
                .waitSeconds(1)
                .splineToLinearHeading(new Pose2d(36, -33, Math.toRadians(90)), Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(36, -24), Math.toRadians(90))
                .splineToLinearHeading(new Pose2d(46, -13, Math.toRadians(90)), Math.toRadians(270))
                .splineToLinearHeading(new Pose2d(46, -50, Math.toRadians(90)), Math.toRadians(270))
                .splineToLinearHeading(new Pose2d(48, -13, Math.toRadians(90)), Math.toRadians(270))
                .splineToLinearHeading(new Pose2d(57, -13, Math.toRadians(90)), Math.toRadians(270))
                .splineToLinearHeading(new Pose2d(57, -50, Math.toRadians(90)), Math.toRadians(270))

                // 3 Score
                .splineToLinearHeading(new Pose2d(35, -57, Math.toRadians(315)), Math.toRadians(0))
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(2, speciY), Math.toRadians(270))
                .waitSeconds(1.25)
                .strafeToLinearHeading(new Vector2d(35, -57), Math.toRadians(315))
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(4, speciY), Math.toRadians(270))
                .waitSeconds(1.25)
                .strafeToLinearHeading(new Vector2d(35, -57), Math.toRadians(315))
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(6, speciY), Math.toRadians(270))
                .waitSeconds(1.25)

                // park
                .strafeToLinearHeading(new Vector2d(48, -60), Math.toRadians(270))

                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_JUICE_DARK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}