package org.firstinspires.ftc.teamcode.mechanism;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MecanumDrive {

    private DcMotor frontLeftMotor, backLeftMotor, frontRightMotor, backRightMotor;
//    private IMU imu;
//    private double headingOffset;

    public void init(HardwareMap hwMap) {
        frontRightMotor = hwMap.get(DcMotor.class, "front_right_motor"); // port 2
        backRightMotor  = hwMap.get(DcMotor.class, "back_right_motor");  // port 0
        frontLeftMotor  = hwMap.get(DcMotor.class, "front_left_motor");  // port 0 expansion
        backLeftMotor   = hwMap.get(DcMotor.class, "back_left_motor");   // port 2 expansion

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);

        frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

// replacing with PinPoint
//        imu = hwMap.get(IMU.class, "imu");
//
//        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
//                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//                RevHubOrientationOnRobot.UsbFacingDirection.UP);
//
//        imu.initialize(new IMU.Parameters(RevOrientation));
    }

    private void drive(double forward, double strafe, double rotate) {
        double frontRightPower = forward - strafe - rotate;
        double backRightPower = forward + strafe - rotate;
        double frontLeftPower = forward + strafe + rotate;
        double backLeftPower = forward - strafe + rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0; // change if going to an outreach event

        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        frontRightMotor.setPower(maxSpeed * (frontRightPower / maxPower));
        backRightMotor.setPower(maxSpeed * (backRightPower / maxPower));
        frontLeftMotor.setPower(maxSpeed * (frontLeftPower / maxPower));
        backLeftMotor.setPower(maxSpeed * (backLeftPower / maxPower));
    }

//    public void driveFieldRelative(double forward, double strafe, double rotate) {
//        double theta = Math.atan2(forward, strafe);
//        double r = Math.hypot(strafe, forward);
//
//        theta = AngleUnit.normalizeRadians(theta -
//                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS) + headingOffset);
//
//        double newForward = r * Math.sin(theta);
//        double newStrafe = r * Math.cos(theta);
//
//        this.drive(newForward, newStrafe, rotate);
//    }

    // using external imu to get heading; heading must be supplied in radians
    public void driveFieldRelative(double forward, double strafe, double rotate, double heading) {
        double newForward = forward * Math.cos(heading) - strafe * Math.sin(heading);
        double newStrafe = forward * Math.sin(heading) + strafe * Math.cos(heading);

        drive(newForward, newStrafe, rotate);
    }

    public void driveRobotRelative(double forward, double strafe, double rotate) {
        drive(forward, strafe, rotate);
    }

//    public void resetYaw() {
//        imu.resetYaw();
//    }
//
//    public void setHeadingOffset(double radiansOffset) {
//        headingOffset = radiansOffset;
//    }
}
