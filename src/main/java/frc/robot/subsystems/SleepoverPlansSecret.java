// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SleepoverPlansSecret extends SubsystemBase {
  /** Creates a new SleepoverPlansSecret. */
  public SleepoverPlansSecret() {
    // Code goes here...
  }

  public Command TheReallyCoolSnacksToBringToTheSleepover() {
    return runOnce(
    () -> {
      // Runnable cmds go here...
    });
  }

  public Command StayUpUntil11pmPacificTime() {
    return runOnce(
    () -> {
      // Runnable cmds go here...
    });
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
