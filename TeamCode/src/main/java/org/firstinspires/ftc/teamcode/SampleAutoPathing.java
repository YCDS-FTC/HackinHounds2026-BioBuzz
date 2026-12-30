//package org.firstinspires.ftc.teamcode;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.pedropathing.utils.Timer;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//
//
//@TeleOp
//public class SampleAutoPathing extends OpMode {
//
//    private Follower follower;
//    private Timer pathTimer, opModeTimer;
//
//    public enum PathState {
//        // START POSITION_END POSITION
//        // DRIVE > MOVEMENT STATE
//        // SHOOT > ATTEMPT TO SCORE
//
//        DRIVE_STARTPOS_SHOOT_POS,
//        SHOOT_PRELOAD
//    }
//
//    PathState pathState;
//
//    private final Pose start = new Pose(125.75, 8.75, Math.toRadians(270));
//    private final Pose flower = new Pose(94.75, 8.75, Math.toRadians(270));
//    private final Pose park = new Pose (123.75, 15.75, Math.toRadians(270));;
//
//    private PathChain driveStartPosFlowerPos;
//
//    public void buildPaths() {
//        // put in coordinates for starting pose > ending pose
//        driveStartPosFlowerPos = follower.pathBuilder()
//                .addPath(new BezierLine(start, flower))
//                .setLinearHeadingInterpolation(start.getHeading(), flower.getHeading())
//                .build();
//    }
//
//    public void statePathUpdate() {
//        switch(pathState) {
//
//        }
//    }
//
//    @Override
//    public void init() {
//
//    }
//
//    @Override
//    public void loop() {
//
//    }
//
//}