package org.firstinspires.ftc.teamcode.opmode.auto;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.mechanism.MecanumDrive;
import org.firstinspires.ftc.teamcode.sensor.Odometry;

@Autonomous(name="Move 6 inches forward", group = "Simple autonomous routines")
public class BioBuzzzAutoSimple extends OpMode {

    /*
     * NOTES:
     * the starting position coordinates on the following lines are for the RED side
     * will need to change starting position when moving to Pedro since it uses a different
     * coordinate system than the FTC SDK
     * */
    private static final double START_POSITION_X = -63.0;
    private static final double START_POSITION_Y = -57.0;
    private static final double START_HEADING = 0;

    private static final double TARGET_POSITION_X = START_POSITION_X + 6.0;
    private static final double DRIVE_POWER = 0.3;     // decrease this value if robot moves too fast and misses target
    private static final double TIMEOUT_SECONDS = 2.0; // just in case the robot doesn't stop

    public enum State {
        MOVING_FORWARD,
        STOPPED
    }

    private final MecanumDrive drive = new MecanumDrive();
    private final Odometry odo = new Odometry();
    private final ElapsedTime stateTimer = new ElapsedTime(); // timer for timeout

    State state;

    @Override
    public void init() {
        drive.init(hardwareMap);
        odo.init(hardwareMap, DistanceUnit.MM, -156.104, -82.0, GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.REVERSED);
        odo.resetToPose(DistanceUnit.INCH, START_POSITION_X, START_POSITION_Y, AngleUnit.DEGREES, START_HEADING);

        state = State.MOVING_FORWARD;
    }

    @Override
    public void init_loop() {
        odo.update();
        telemetry.addData("Position - ", odo.getPositionString(DistanceUnit.INCH, AngleUnit.DEGREES));
    }

    @Override
    public void start() {
        stateTimer.reset();
    }

    @Override
    public void loop() {
        odo.update();
        double xPosition = odo.getXPosition(DistanceUnit.INCH);

        switch (state) {
            case MOVING_FORWARD:
                if (xPosition >= TARGET_POSITION_X || stateTimer.seconds() > TIMEOUT_SECONDS) {
                    // stop the robot if reached target or if timeout occurred
                    drive.driveRobotRelative(0.0, 0.0, 0.0);
                    state = State.STOPPED;
                } else {
                    // otherwise, keep moving forward
                    drive.driveRobotRelative(DRIVE_POWER, 0.0, 0.0);
                }
                break;
            case STOPPED:
                drive.driveRobotRelative(0.0, 0.0, 0.0);
                break;
        }
    }
}
