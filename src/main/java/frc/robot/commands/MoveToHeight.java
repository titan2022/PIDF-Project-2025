package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ElevatorSubsystem;

public class MoveToHeight extends Command {

  private final ElevatorSubsystem m_elevator;
  private final double m_targetHeight;

  public MoveToHeight(ElevatorSubsystem elevator, double targetHeightMeters) {
    this.m_elevator = elevator;
    this.m_targetHeight = targetHeightMeters;
    addRequirements(elevator);
  }

  @Override
  public void initialize() {
    // Set closed-loop target height
    m_elevator.setHeight(m_targetHeight);
  }

  @Override
  public boolean isFinished() {
    // Stop when we're within tolerance
    return m_elevator.atTarget();
  }
}