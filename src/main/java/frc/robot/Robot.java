package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.MoveToHeight;
import frc.robot.subsystems.ElevatorSubsystem;

public class Robot extends TimedRobot {

  // Subsystems
  private ElevatorSubsystem m_elevator;

  // Controller
  private XboxController m_driverController;

  // Buttons
  private JoystickButton m_lowButton;
  private JoystickButton m_midButton;
  private JoystickButton m_highButton;

  @Override
  public void robotInit() {
    // Implement this
  }

  @Override
  public void robotPeriodic() {
    // Runs all command-based stuff and calls SubsystemBase.periodic()
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledInit() {
    // Nothing
  }

  @Override
  public void teleopInit() {
    // Nothing
  }

  @Override
  public void teleopPeriodic() {
    // Nothing
  }

  @Override
  public void autonomousInit() {
    // Nothing
  }

  @Override
  public void autonomousPeriodic() {
    // Nothing
  }

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {
    // Nothing
  }
}
