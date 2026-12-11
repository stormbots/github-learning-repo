// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LabubuFactorCalculator extends SubsystemBase {
    public LabubuFactorCalculator() {
        // stuff goes here...
    }
    
    public Command CalculateVariables() {
        return runOnce(
            () -> {
                // runnable command goes here...
            });
    }

    @Override
    public void periodic() {
        // stuff that happens a lot goes here...
    }
}