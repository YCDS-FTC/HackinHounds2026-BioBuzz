package org.firstinspires.ftc.teamcode.opmode.tutorials;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@Config
@Utility(name = "OuttakeTuner")
public class OuttakeTunerContollerVersion extends OpMode {

    private FtcDashboard ftcDashboard;
    private Telemetry dashboardTelemetry;

    DcMotorEx motorOuttake;
    PIDFController motorOuttakeController;
    double currentVelocity;
    double highestVelocity = 0.0;

    public static double p = 0.0;
    public static double i = 0.0;
    public static double d = 0.0;
    public static double f = 0.0;
    public static double target = 0.0;

    @Override
    public void init() {
        ftcDashboard = FtcDashboard.getInstance();
        dashboardTelemetry = ftcDashboard.getTelemetry();
        ftcDashboard.setTelemetryTransmissionInterval(25);

        motorOuttake = hardwareMap.get(DcMotorEx.class, "motor_outtake");
        motorOuttake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motorOuttake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motorOuttakeController = new PIDFController(p, i, d, f);
    }

    @Override
    public void loop() {
        motorOuttakeController.setPIDF(p, i, d, f);
        double power = motorOuttakeController.calculate(motorOuttake.getVelocity(), target);
        motorOuttake.setPower(power);
        currentVelocity = motorOuttake.getVelocity();

        if (currentVelocity > highestVelocity) {
            highestVelocity = currentVelocity;
        }


        if (gamepad1.y) {
            target = target + 10;
        }
        else if (gamepad1.a) {
            target = target - 10;
        }

//        TelemetryPacket packet = new TelemetryPacket();
//        packet.put("target", target);
//        packet.put("outtakeVelocity", currentVelocity);
//        ftcDashboard.sendTelemetryPacket(packet);

        dashboardTelemetry.addData("Current Velocity: ", currentVelocity);
        dashboardTelemetry.addData("Highest Velocity: ", highestVelocity);
        dashboardTelemetry.addData("Target: ", target);
        dashboardTelemetry.update();

        telemetry.addData("Current Velocity: ", currentVelocity);
        telemetry.addData("Highest Velocity: ", highestVelocity);
        telemetry.addData("Target: ", target);
        telemetry.update();
    }
}