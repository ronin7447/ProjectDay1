// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.util.Units;
import swervelib.math.Matter;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean constants. This
 * class should not be used for any other purpose. All constants should be declared globally (i.e. public static). Do
 * not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants
{

  public static final double ROBOT_MASS = (148 - 20.3) * 0.453592; // 32lbs * kg per pound
  public static final Matter CHASSIS    = new Matter(new Translation3d(0, 0, Units.inchesToMeters(8)), ROBOT_MASS);
  public static final double LOOP_TIME  = 0.13; //s, 20ms + 110ms sprk max velocity lag

  public static boolean isReducedSpeed = false; // Flag to toggle reduced speed
  public static final double MAX_SPEED_NORMAL = Units.feetToMeters(5); // Normal max speed
  public static final double MAX_SPEED_REDUCED = Units.feetToMeters(2); // Reduced max speed

  public static double getMaxSpeed() {
    return isReducedSpeed ? MAX_SPEED_REDUCED : MAX_SPEED_NORMAL;
  }


  public static final double DECREASED_SPEED  = 0.5; // Distance units
  // Maximum speed of the robot in meters per second, used to limit acceleration.


  public static final class DrivebaseConstants
  {

    // Hold time on motor brakes when disabled
    public static final double WHEEL_LOCK_TIME = 10; // seconds
  }

  public static final class LimelightConstants {

    public static final String FRONTLL = "limelight-front";
    public static final String BACKLL = "limelight-back";

    public static final int[] CORAL_IDS = {};
  }

  public static class ShooterConstants {
    public static final int SHOOTER_MOTORID = 14;

    public static final int SHOOTER_SPEED_HIGH = 2;
    public static final int SHOOTER_REVERSE_SPEED = 4;
  }

  public static class OperatorConstants
  {

    // Joystick Deadband
    public static final double DEADBAND         = 0.3;   // RL modify from 0.1 to 0.3
    public static final double LEFT_Y_DEADBAND  = 0.3;    // RL modify from 0.1 to 0.3
    public static final double RIGHT_X_DEADBAND = 0.3;   // RL modify from 0.1 to 0.3
    public static final double TURN_CONSTANT    = 6;
    
    // Secondary Operator Joystick
    // public static final int JOYSTICK_UP = 0;
    // public static final int JOYSTICK_RIGHT = 90;
    // public static final int JOYSTICK_DOWN = 180;
    // public static final int JOYSTICK_LEFT = 270;

    public static final int AXIS_X = 0;
    public static final int AXIS_Y = 1;

    // Secondary Operator Buttons
    public static final int BUTTON_1 = 1;
    public static final int BUTTON_2 = 2;
    public static final int BUTTON_3 = 3;
    public static final int BUTTON_4 = 4;
    public static final int BUTTON_5 = 5;
    public static final int BUTTON_6 = 6;
    public static final int BUTTON_7 = 7;
    public static final int BUTTON_8 = 8;
    public static final int BUTTON_9 = 9;
    public static final int BUTTON_10 = 10;
  }

  public static final class VisionConstants {

    //public static final double TAG_TO_CAMERA_DIFF = 10.00;
    public static final double X_REEF_ALIGNMENT_P = 3.35;
    public static final double Y_REEF_ALIGNMENT_P = 2.875;
    public static final double ROT_REEF_ALIGNMENT_P = 0.012;

    public static final double ROT_SETPOINT_REEF_ALIGNMENT = 0;  // Rotation
    public static final double ROT_TOLERANCE_REEF_ALIGNMENT = 0.05;
    public static final double X_SETPOINT_REEF_ALIGNMENT = -0.18;  // Vertical pose
    public static final double X_TOLERANCE_REEF_ALIGNMENT = 0.05;


    // Offsets for command
    public static final double Y_SETPOINT_REEF_ALIGNMENT_CENTER = 0.0;  // Horizontal pose
    public static final double Y_SETPOINT_REEF_ALIGNMENT_LEFT = -0.223;
    public static final double Y_SETPOINT_REEF_ALIGNMENT_RIGHT = 0.223;




    public static final double Y_TOLERANCE_REEF_ALIGNMENT = 0.05;

    public static final double DONT_SEE_TAG_WAIT_TIME = 1;
    public static final double POSE_VALIDATION_TIME = 0.3;

    //Offsets for moving a little
    public static final double MOVEALITTLE_LEFT = 1;
    public static final double MOVEALITTLE_RIGHT = -1;
    public static final double DISTANCE_TOLERANCE = 0.05;   // Tolerance in meters
    public static final double ANGLE_TOLERANCE = 0.1;       // Tolerance in radians


  }


}
