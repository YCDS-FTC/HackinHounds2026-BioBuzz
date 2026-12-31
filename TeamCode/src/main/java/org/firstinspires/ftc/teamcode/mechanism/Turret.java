package org.firstinspires.ftc.teamcode.mechanism;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.util.Convert;

@Config
public class Turret {

    private Servo servoHood, servoTurretSwivel;
    private MotorEx motorOuttake;
    private PIDFController shooterController;

    private  double outtakeSpeed;
    //private int overCurrentCount;

    enum shooterState {
        ON,
        OFF,
    }
    private shooterState currentShooterState;

    //private static final double MAX_CURRENT = 5.0;
    private static final int MAX_OVERCURRENT_COUNT = 5;
    public static double MAX_SWIVEL_ANGLE = 90.0;
    public static double MIN_SWIVEL_ANGLE = 0.0;
    public static double MAX_HOOD_ANGLE = 90.0;
    public static double MIN_HOOD_ANGLE = 0.0;
    public static double MIN_OUTTAKE_SPEED = 1.0;
    double currentVelocityTicks;
    public static double p = 15;
    public static double i = 0.0;
    public static double d = 0.0;
    public static double f = 2.9;
    public static double ks = 230;
    private static final double DESIRED_SHOOTER_RPM = -2250;
    public static double target_rpm = DESIRED_SHOOTER_RPM;
    private static double GOBILDA_MOTOR_6000RPM_PPR = 28;
    private static double GOBILDA_MOTOR_6000RPM_RPM = 6000;



    public void init(HardwareMap hwMap) {
        servoHood = hwMap.get(Servo.class, "servo_hood");
        servoTurretSwivel = hwMap.get(Servo.class, "servo_turret_swivel");
        motorOuttake = new MotorEx(hardwareMap, "motor_outtake", GOBILDA_MOTOR_6000RPM_PPR, GOBILDA_MOTOR_6000RPM_RPM);
        motorOuttake.setRunMode(Motor.RunMode.VelocityControl);
        motorOuttake.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        motorOuttake.setVeloCoefficients(p, i, d);
        motorOuttake.setFeedforwardCoefficients(ks, f);
        currentShooterState = shooterState.OFF;
        //motorOuttake.setCurrentAlert(MAX_CURRENT, CurrentUnit.AMPS);
        //overCurrentCount = 0;
    }

    public void setHoodAngle(double hoodAngle) {
        servoHood.setPosition(hoodAngle);
    }

    public void setTurretAngle(double swivelAngle) {
        servoTurretSwivel.setPosition(swivelAngle);
    }

    public void enableOuttake() {
        target_rpm = DESIRED_SHOOTER_RPM;
    }

    public void disableOuttake() {
        target_rpm = 0.0;
    }

    public void updateOuttakeState(boolean outtakeOn, boolean outtakeOff) {
        switch (currentShooterState) {
            case ON:
                if (outtakeOff) {
                    currentShooterState = shooterState.OFF;
                    disableOuttake();
                }
                break;
            case OFF:
                if (outtakeOn) {
                    currentShooterState = shooterState.ON;
                    enableOuttake();
                }
                break;
        }
//        motorOuttake.setVeloCoefficients(p, i, d);
//        motorOuttake.setFeedforwardCoefficients(ks, f);
        motorOuttake.setVelocity(Convert.rpm_to_ticks(GOBILDA_MOTOR_6000RPM_PPR, target_rpm));
        currentVelocityTicks = motorOuttake.getVelocity();
    }
}
