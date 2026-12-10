package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.mechanism.Intake;
import org.firstinspires.ftc.teamcode.mechanism.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanism.Turret;
import org.firstinspires.ftc.teamcode.mechanism.Transfer;
import org.firstinspires.ftc.teamcode.sensor.Odometry;

@TeleOp
public class BioBuzzBotOpmode extends OpMode {

    MecanumDrive drive = new MecanumDrive();
    Intake intake = new Intake();
    Transfer transfer = new Transfer();
    Turret turret = new Turret();
    Odometry odo = new Odometry();

    double forward, strafe, rotate;
    double hoodAngle, swivelAngle;

    boolean intakeIn, intakeOut, intakeStop;
    boolean outtakeOn, outtakeOff;

    @Override
    public void init() {
        drive.init(hardwareMap);
        intake.init(hardwareMap);
        intakeIn = intakeOut = false;
        transfer.init(hardwareMap);
        turret.init(hardwareMap);
        odo.init(hardwareMap, DistanceUnit.MM, -156.104, -82.0, GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.REVERSED);
        outtakeOn = outtakeOff = false;
        hoodAngle = swivelAngle = 0.0;
    }

    @Override
    public void start() {
        // if on BLUE and robot is starting on audience side, set to 90º
        // if on RED and robot is starting on audience side, set to -90º
        // otherwise set to 0
        // for other starting positions, figure it out.
        drive.setHeadingOffset(Math.toRadians(0));
    }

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
        intakeStop = gamepad2.dpad_down;

        drive.driveFieldRelative(forward, strafe, rotate);
        intake.updateIntakeState(intakeIn, intakeOut, intakeStop);
        transfer.updateTransferState(intake.getState());
        turret.updateOuttakeState(outtakeOn, outtakeOff);
        turret.setHoodAngle(hoodAngle);
        turret.setTurretAngle(swivelAngle);

        telemetry.addData("Position - ", odo.getPositionString(DistanceUnit.INCH, AngleUnit.DEGREES));
    }
}