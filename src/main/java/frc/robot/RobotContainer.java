// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

// Team 7447 Ronin Robotics
// Project Day October 3, 2025

package frc.robot;

import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

/*
  !IMPORTANT!
  Commented code for when you finish your subsystem
  Bind buttons for it here! -Kaden
*/
//import frc.robot.subsystems.ExampleSubsystem;


public class RobotContainer {

  // Xbox Controller Object
  private final CommandXboxController driverXbox = new CommandXboxController(0);


/*
  !IMPORTANT!
  Commented code for creating the ExampleSubsystem object; rename if necessary! -Kaden
*/
  //private final ExampleSubsystem example = new ExampleSubsystem();


  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    driverXbox.y().onTrue((Commands.runOnce(() -> {
      CommandScheduler.getInstance().cancelAll();
    })));


    // Write your binding under this commented line! An example is given above. -Kaden





  }
}
