package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return null;
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("front_left_motor");
        c.frontRightName.set("front_right_motor");
        c.backLeftName.set("back_left_motor");
        c.backRightName.set("back_right_motor");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odo");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-6.891285453255722);
        c.yPodOffset.set(-1.548427371528205);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3136074737218697);
                Controller secondaryTranslationalForward = Controller.proportional(0.11586958179420102);
                Controller primaryTranslationalLateral = Controller.proportional(0.38853110515416817);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14355186161213215);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01360316478955635));
                c.brake.set(Controller.proportionalFeedforward(0.011562690071122898));

                c.headingFeedback.set(Controller.proportional(5.507367471208839));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.0583206294473598, 0.0077019436380374095));

                c.linearBrakeCoefficients.set(Matrix.diag(0.07030923687945885, 0.047667079809643895));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0020474000516233428, 0.0023405144730677574));

                c.maxAchievableForwardVelocity.set(68.6351783518728);
                c.maxAchievableStrafeVelocity.set(20.727264779870378);
                c.naturalForwardDeceleration.set(26.201280510209095);
                c.naturalStrafeDeceleration.set(57.513236705170044);
            }
    );
}