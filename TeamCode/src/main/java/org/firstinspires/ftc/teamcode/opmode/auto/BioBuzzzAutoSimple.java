package org.firstinspires.ftc.teamcode.opmode.auto;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.mechanism.Intake;
import org.firstinspires.ftc.teamcode.mechanism.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanism.Transfer;
import org.firstinspires.ftc.teamcode.mechanism.Turret;
import org.firstinspires.ftc.teamcode.sensor.Odometry;

@Autonomous
public class BioBuzzzAutoSimple extends OpMode {

    MecanumDrive drive = new MecanumDrive();
    Intake intake = new Intake();
    Transfer transfer = new Transfer();
    Turret turret = new Turret();
    Odometry odo = new Odometry();

    public enum State {
        MOVING_FORWARD,
        STOPPED
    }

    State state;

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
        // the starting field coordinates on the following line are for the RED side, and may be incorrect ...
        // will definitely need to change starting position when moving to Pedro since it seems to use a different coordinate system
        // than what is described in the goBilda pinpoint documentation
        odo.setPosition(DistanceUnit.INCH, 135.0, 15.0, AngleUnit.DEGREES, 180);
        state = State.MOVING_FORWARD;
        outtakeOn = outtakeOff = false;
        hoodAngle = swivelAngle = 0.0;
    }

    @Override
    public void loop() {
        // TODO: move forward 6 inches
        // moving forward, should reduce the xPosition by 6 inches from 135 to 129
        // if coordinate assumptions are correct

        odo.update();
        double xPosition = odo.getXPosition(DistanceUnit.INCH);

        switch (state) {
            case MOVING_FORWARD:
                if (xPosition < 129.0) {
                    drive.driveFieldRelative(0.0, 0.0, 0.0);
                    state = State.STOPPED;
                } else {
                    drive.driveFieldRelative(-0.5, 0.0, 0.0); // move forward at half speed
                }
                break;
            case STOPPED:
                drive.driveFieldRelative(0.0, 0.0, 0.0);
                break;
        }
    }
}
