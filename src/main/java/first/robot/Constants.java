// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
    public static class OperatorConstants {
        public static final int DRIVER_CONTROLLER_PORT = 0;
    }

    public static class ElevatorConstants {
        public static final int ELEVATOR_MOTOR_LEFT_ID = 0; // Placeholder value
        public static final int ELEVATOR_MOTOR_RIGHT_ID = 1; // Placeholder value

        public static final double ELEVATOR_UP_LEFT = 10; // Placeholder value
        public static final double ELEVATOR_UP_RIGHT = -10; // Placeholder value
        public static final double ELEVATOR_DOWN_LEFT = 0; // Placeholder value
        public static final double ELEVATOR_DOWN_RIGHT = 0; // Placeholder value
    }
}
