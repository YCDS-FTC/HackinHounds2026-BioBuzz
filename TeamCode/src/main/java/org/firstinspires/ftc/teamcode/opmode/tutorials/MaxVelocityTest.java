package org.firstinspires.ftc.teamcode.opmode.tutorials;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.robotcore.internal.ftdi.eeprom.FT_EE_232A_Ctrl;

@Config
@TeleOp
public class MaxVelocityTest extends LinearOpMode {
    DcMotorEx motor;
    double currentVelocity;
    double maxVelocity = 0.0;

    private FtcDashboard ftcDashboard;
     PIDFController shooterController;

    public static double p = 0.0;
    public static double i = 0.0;
    public static double d = 0.0;
    public static double f = 0.0;

    public static double target = 0.0;

    @Override
    public void runOpMode() {
        ftcDashboard = FtcDashboard.getInstance();
        ftcDashboard.setTelemetryTransmissionInterval(25);
        motor = hardwareMap.get(DcMotorEx.class, "motor_outtake");
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterController = new PIDFController(p,i,d,f);
        waitForStart();

        while (opModeIsActive()) {
            shooterController.setPIDF(p,i,d,f);


            double power = shooterController.calculate(motor.getVelocity(), target);
            motor.setPower(power);
            currentVelocity = motor.getVelocity();

            if (currentVelocity > maxVelocity) {
                maxVelocity = currentVelocity;
            }

            TelemetryPacket packet = new TelemetryPacket();
            packet.put("target", target);
            packet.put("motorVelocity", currentVelocity);
            ftcDashboard.sendTelemetryPacket(packet);
            telemetry.addData("Current Velocity", currentVelocity);
            telemetry.addData("Maximum Velocity", maxVelocity);
            telemetry.addData("Target", target);
            telemetry.update();
        }
    }
}
