package org.firstinspires.ftc.teamcode.sensor;

import static android.os.SystemClock.sleep;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

import java.util.Locale;

public class Odometry {

    /*
     * NOTES: FTC Field Coordinates are the standard way to refer to where a robot, or game element,
     * is on the field. They start at the center of the field at 0,0,0. X increases as you move towards
     * the audience, and Y increases as you move towards the blue alliance.
     * */
    private GoBildaPinpointDriver odo; // Declare OpMode member for the Odometry Computer

    // xOffset and yOffset are specified in millimeters
    // read goBilda pinpoint documentation for details on how to set these values
    public void init(HardwareMap hwMap, DistanceUnit distanceUnit, double xOffset, double yOffset, GoBildaPinpointDriver.EncoderDirection xEncoderDir, GoBildaPinpointDriver.EncoderDirection yEncoderDir) {
        odo = hwMap.get(GoBildaPinpointDriver.class,"odo");
        odo.setOffsets(xOffset, yOffset, distanceUnit); // these are tuned for 3110-0002-0001 Product Insight #1
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        odo.setEncoderDirections(xEncoderDir, yEncoderDir);
        odo.resetPosAndIMU();
        sleep(300);  // wait for IMU to calibrate after calling resetPosAndIMU()
    }

    public void resetPosAndIMU() {
        odo.resetPosAndIMU();
    }

    public void update() {
        odo.update();
    }

    public Pose2D getPose2D() {
        return odo.getPosition();
    }

    public double getXPosition(DistanceUnit distanceUnit) {
        return getPose2D().getX(distanceUnit);
    }

    public double getYPosition(DistanceUnit distanceUnit) {
        return getPose2D().getY(distanceUnit);
    }

    public double getHeading(AngleUnit angleUnit) {
        return getPose2D().getHeading(angleUnit);
    }

    public String getPositionString(DistanceUnit distanceUnit, AngleUnit angleUnit) {
        return String.format(Locale.US, "{X: %.3f, Y: %.3f, H: %.3f}", getXPosition(distanceUnit), getYPosition(distanceUnit), getHeading(angleUnit));
    }

    public void setPosition(DistanceUnit distanceUnit, double xPosition, double yPosition, AngleUnit angleUnit, double heading) {
        odo.setPosition(new Pose2D(distanceUnit, xPosition, yPosition, angleUnit, heading));
    }

    // TODO: add method to get velocity (x, y, and heading) return as String
}
