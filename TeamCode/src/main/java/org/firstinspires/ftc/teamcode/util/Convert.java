package org.firstinspires.ftc.teamcode.util;

public class Convert {

    public static double rpm_to_ticks(double ticks_per_rev, double rpm) {
        return (rpm * ticks_per_rev) / 60;
    }

    public static double ticks_to_rpm(double ticks_per_rev, double ticks) {
        return (ticks * 60) / ticks_per_rev;
    }
}
