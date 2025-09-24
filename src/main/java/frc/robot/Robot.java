// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.networktables.NetworkTableInstance;

import com.pathplanner.lib.commands.PathfindingCommand;
import com.pathplanner.lib.path.GoalEndState;
import com.pathplanner.lib.path.PathConstraints;
import com.pathplanner.lib.path.PathPlannerPath;
import com.pathplanner.lib.path.PathPoint;
import com.pathplanner.lib.pathfinding.Pathfinding;

import com.pathplanner.lib.util.PathPlannerLogging;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;

import edu.wpi.first.math.util.Units;
import edu.wpi.first.net.PortForwarder;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.DriverStation;

import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

import java.util.ArrayList;
import java.util.List;

public class Robot extends TimedRobot {

  private static Robot instance;
  private Command m_autonomousCommand;
  private RobotContainer m_robotContainer;

  private Timer disabledTimer;

  private final AddressableLED m_led;
  private final AddressableLEDBuffer m_ledBuffer;

  private final Field2d m_field = new Field2d();

  /** Called once at the beginning of the robot program. */
  public Robot() {
    // PWM port 9
    // Must be a PWM header, not MXP or DIO
    m_led = new AddressableLED(0);

    // Reuse buffer
    // Default to a length of 60, start empty output
    // Length is expensive to set, so only set it once, then just update data
    m_ledBuffer = new AddressableLEDBuffer(180);
    m_led.setLength(m_ledBuffer.getLength());

    // Set the data
    m_led.setData(m_ledBuffer);
    m_led.start();

    instance = this;
  }

  public static Robot getInstance() {
    return instance;
  }

  @Override
  public void robotInit() {
    // Pathfinding.setPathfinder(new LocalADStarAK());

    // Instantiate our RobotContainer (sets up button bindings and commands)
    m_robotContainer = new RobotContainer();

    // // ----- BACK LIMELIGHT CAMERA -----

    PortForwarder.add(5801, "limelight-back.local", 5801);
    PortForwarder.add(5800, "limelight-back.local", 5800);
    PortForwarder.add(5805, "limelight-back.local", 5805);
    java.util.logging.Logger.getLogger("edu.wpi.first.cameraserver.CameraServer")
        .setLevel(java.util.logging.Level.SEVERE);

    // Create a timer to manage disabling motor brake after a delay.
    disabledTimer = new Timer();

    // very dangerous for test!!
    // make sure to remove
    // m_robotContainer.resetElevatorforRC();

    if (isSimulation()) {
      DriverStation.silenceJoystickConnectionWarning(true);
    }

    PathfindingCommand.warmupCommand().schedule();

    
    SmartDashboard.putData("FieldData", m_field);

    PathPlannerLogging.setLogActivePathCallback(
    poses -> m_field.getObject("activePath").setPoses(poses));
    
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();

    // Update front NetworkTable value (e.g., tx) on the SmartDashboard.
    double tx_val = NetworkTableInstance.getDefault().getTable("front")
                      .getEntry("tx").getDouble(0.0);
    SmartDashboard.putNumber("Front TX", tx_val);

    SmartDashboard.putNumber("Match Time", DriverStation.getMatchTime());
    SmartDashboard.putNumber("Voltage", Math.floor(RobotController.getBatteryVoltage() * 100) / 100);

  }

  @Override
  public void disabledInit() {
    m_robotContainer.setMotorBrake(true);
    disabledTimer.reset();
    disabledTimer.start();
  }

  @Override
  public void disabledPeriodic() {
    if (disabledTimer.hasElapsed(Constants.DrivebaseConstants.WHEEL_LOCK_TIME)) {
      m_robotContainer.setMotorBrake(false);
      disabledTimer.stop();
    }
  }

  @Override
  public void autonomousPeriodic() {
  }

  @Override
  public void teleopInit() {
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    } else {
      CommandScheduler.getInstance().cancelAll();
    }
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void teleopPeriodic() {
    if (Pathfinding.isNewPathAvailable()) {
      System.out.println("new path found!");
      PathConstraints constraints = new PathConstraints(
        0.5
        , 1.0
        ,
        Units.degreesToRadians(540), Units.degreesToRadians(720));
        GoalEndState end = new GoalEndState(0.0, new Rotation2d());

        PathPlannerPath e = Pathfinding.getCurrentPath(constraints, end);

        List<Pose2d> allPoses = new ArrayList<>();

        // allPoses.addAll(e.getAllPathPoints().stream().map(point -> new Pose2d(point.position.getX(), point.position.getY(), new Rotation2d())).collect(Collectors.toList()));
        for (PathPoint point : e.getAllPathPoints()) {
          allPoses.add(new Pose2d(point.position.getX(), point.position.getY(), new Rotation2d()));
        }
        
        m_field.getObject("path").setPoses(allPoses);
      }

  }

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {
  }

  @Override
  public void simulationInit() {
  }

  @Override
  public void simulationPeriodic() {
  }
}
