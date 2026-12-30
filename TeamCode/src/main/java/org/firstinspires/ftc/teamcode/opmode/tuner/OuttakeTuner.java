package org.firstinspires.ftc.teamcode.opmode.tuner;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Convert;

@Config
@Utility(name = "OuttakeTuner")
public class OuttakeTuner extends OpMode {

    private FtcDashboard ftcDashboard;
    private Telemetry dashboardTelemetry;

//    private DcMotorEx motorOuttake;
    private MotorEx motorOuttake;
    private static double GOBILDA_MOTOR_6000RPM_PPR = 28;
    private static double GOBILDA_MOTOR_6000RPM_RPM = 6000;
//    DcMotorEx motorOuttake;
//    PIDFController motorOuttakeController;
    double currentVelocityTicks;
//    double highestVelocity = 0.0;

    public static double p = 15;
    public static double i = 0.0;
    public static double d = 0.0;
    public static double f = 2.9;
    public static double ks = 230;
    public static double target_rpm = -2200;

    @Override
    public void init() {
        ftcDashboard = FtcDashboard.getInstance();
        ftcDashboard.setTelemetryTransmissionInterval(25);

        motorOuttake = new MotorEx(hardwareMap, "motor_outtake", GOBILDA_MOTOR_6000RPM_PPR, GOBILDA_MOTOR_6000RPM_RPM);
        motorOuttake.setRunMode(Motor.RunMode.VelocityControl);
        motorOuttake.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        motorOuttake.setVeloCoefficients(p, 0, 0);
        motorOuttake.setFeedforwardCoefficients(ks, f);

//        motorOuttake = hardwareMap.get(DcMotorEx.class, "motor_outtake");
//        motorOuttake.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//        motorOuttake.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        motorOuttakeController = new PIDFController(p, i, d, f);
    }

    @Override
    public void loop() {
//        motorOuttake.setVeloCoefficients(p, i, d);
        //motorOuttake.setFeedforwardCoefficients();

//        motorOuttakeController.setPIDF(p, i, d, f);
//        double output = motorOuttakeController.calculate(motorOuttake.getVelocity(), target);
//        motorOuttake.setPower(power);


        motorOuttake.setVeloCoefficients(p, i, d);
        motorOuttake.setFeedforwardCoefficients(ks, f);
//        motorOuttake.set(target_rpm / 6000);
        motorOuttake.setVelocity(Convert.rpm_to_ticks(GOBILDA_MOTOR_6000RPM_PPR, target_rpm));
        currentVelocityTicks = motorOuttake.getVelocity();

        TelemetryPacket packet = new TelemetryPacket();
        packet.put("p", p);
        packet.put("i", i);
        packet.put("d", d);
        packet.put("f", f);
        packet.put("target", target_rpm);
        packet.put("currentVelocity (RPM)", Convert.ticks_to_rpm(GOBILDA_MOTOR_6000RPM_PPR, currentVelocityTicks));
        ftcDashboard.sendTelemetryPacket(packet);

        telemetry.addData("Current Velocity (RPM): ", Convert.ticks_to_rpm(GOBILDA_MOTOR_6000RPM_PPR, currentVelocityTicks));
        telemetry.addData("Target (RPM): ", target_rpm);
        telemetry.update();
    }
}