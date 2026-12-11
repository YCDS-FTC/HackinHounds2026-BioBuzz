package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.mechanism.Intake;
import org.firstinspires.ftc.teamcode.mechanism.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanism.Turret;
import org.firstinspires.ftc.teamcode.mechanism.Transfer;
import org.firstinspires.ftc.teamcode.sensor.Odometry;

@TeleOp
public class BioBuzzBotTeleOp extends OpMode {

    private static final double ROBOT_LENGTH = 18.0;
    private static final double ROBOT_WIDTH = 18.0;
    private static final double START_POSITION_X = 0;
    private static final double START_POSITION_Y = -72 + (ROBOT_LENGTH / 2);
    private static final double START_HEADING = 90;  // back against RED wall, change to -90 if back against BLUE wall
                                                     // 180 if back against audience wall, 0 if back against judge table wall

    private static final double DRIVER_FORWARD_DEG = 90;  // back against RED wall, change to -90 if back against BLUE wall


    MecanumDrive drive = new MecanumDrive();
    Intake intake = new Intake();
    Transfer transfer = new Transfer();
    Turret turret = new Turret();
    Odometry odo = new Odometry();

    double forward, strafe, rotate, heading;
    double hoodAngle, swivelAngle;

    boolean intakeIn, intakeOut, intakeStop;
    boolean outtakeOn, outtakeOff;

    @Override
    public void init() {
        drive.init(hardwareMap);
        intake.init(hardwareMap);
        transfer.init(hardwareMap);
        turret.init(hardwareMap);
        odo.init(hardwareMap, DistanceUnit.MM, -156.104, -82.0, GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.REVERSED);

        intakeIn = intakeOut = false;
        outtakeOn = outtakeOff = false;
        hoodAngle = swivelAngle = 0.0;
    }

    @Override
    public void init_loop() {
        // for standalone TeleOp testing only; don't press X during a match
        // as it will reset the pose data stored in the pinpoint
        if (gamepad1.xWasPressed()) {
            odo.resetToPose(DistanceUnit.INCH, START_POSITION_X, START_POSITION_Y, AngleUnit.DEGREES, START_HEADING);
        }

        odo.update();
        telemetry.addLine("Press X to reset to the the teleop start pose (not for competition)");
        telemetry.addData("Position - ", odo.getPositionString(DistanceUnit.INCH, AngleUnit.DEGREES));
    }

//    @Override
//    public void start() {
//        // if on BLUE and robot is starting on audience side, set to 90º
//        // if on RED and robot is starting on audience side, set to -90º
//        // otherwise set to 0
//        // for other starting positions, figure it out.
//        drive.setHeadingOffset(Math.toRadians(0));
//    }

    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        outtakeOn = gamepad2.right_bumper;
        outtakeOff = gamepad2.left_bumper;

        hoodAngle = gamepad2.right_trigger;
        swivelAngle = gamepad2.left_trigger;

        intakeIn = gamepad2.x;
        intakeOut = gamepad2.a;
        intakeStop = gamepad2.y;

        odo.update();
        heading = odo.getHeading(AngleUnit.RADIANS) - Math.toRadians(DRIVER_FORWARD_DEG);

        drive.driveFieldRelative(forward, strafe, rotate, heading);
        intake.updateIntakeState(intakeIn, intakeOut, intakeStop);
        transfer.updateTransferState(intake.getState());
        turret.updateOuttakeState(outtakeOn, outtakeOff);
        turret.setHoodAngle(hoodAngle);
        turret.setTurretAngle(swivelAngle);

        telemetry.addData("Position - ", odo.getPositionString(DistanceUnit.INCH, AngleUnit.DEGREES));
    }
}