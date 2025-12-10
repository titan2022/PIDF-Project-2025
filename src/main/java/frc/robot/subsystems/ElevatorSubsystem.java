package frc.robot.subsystems;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.networktables.GenericEntry;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.motorcontrol.PWMTalonFX;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.wpilibj.simulation.EncoderSim;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismRoot2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ElevatorConstants;

public class ElevatorSubsystem extends SubsystemBase {

  // --- --- --- DO NOT EDIT BELOW --- --- ---
  // Simulation variables
  private final ElevatorSim m_elevatorSim;
  private final EncoderSim m_encoderSim;

  // Visualization
  private final Mechanism2d m_mech2d;
  private final MechanismLigament2d m_elevatorLigament;

  // Shuffleboard entries for live tuning
  private final GenericEntry m_kPEntry;
  private final GenericEntry m_kIEntry;
  private final GenericEntry m_kDEntry;
  private final GenericEntry m_kSEntry;
  private final GenericEntry m_kGEntry;
  private final GenericEntry m_kVEntry;
  private final GenericEntry m_targetHeightEntry;
  // --- --- --- DO NOT EDIT ABOVE --- --- ---

  private double m_targetHeightMeters;

  public ElevatorSubsystem() {
    // Implement the rest

    // --- --- --- DO NOT EDIT BELOW --- --- ---
    if (RobotBase.isSimulation()) {
      m_elevatorSim = new ElevatorSim(
          DCMotor.getNEO(1),
          ElevatorConstants.kGearing,
          ElevatorConstants.kCarriageMassKg,
          ElevatorConstants.kDrumRadiusMeters,
          ElevatorConstants.kMinHeightMeters,
          ElevatorConstants.kMaxHeightMeters,
          true, // simulate gravity
          m_targetHeightMeters);
      m_encoderSim = new EncoderSim(m_encoder);
    } else {
      m_elevatorSim = null;
      m_encoderSim = null;
    }

    // Mechanism2d to show elevator position
    m_mech2d = new Mechanism2d(
        2.0, ElevatorConstants.kMaxHeightMeters + 0.5); // width, height visible area
    MechanismRoot2d root = m_mech2d.getRoot("ElevatorRoot", 1.0, 0.0);
    m_elevatorLigament = root.append(
        new MechanismLigament2d("Carriage", getHeightMeters(), 90.0));

    // Shuffleboard setup
    ShuffleboardTab tab = Shuffleboard.getTab("Elevator");
    tab.add("Mechanism", m_mech2d);

    m_kPEntry = tab.add("kP", ElevatorConstants.kP).getEntry();
    m_kIEntry = tab.add("kI", ElevatorConstants.kI).getEntry();
    m_kDEntry = tab.add("kD", ElevatorConstants.kD).getEntry();
    m_kSEntry = tab.add("kS", ElevatorConstants.kS).getEntry();
    m_kGEntry = tab.add("kG", ElevatorConstants.kG).getEntry();
    m_kVEntry = tab.add("kV", ElevatorConstants.kV).getEntry();

    m_targetHeightEntry = tab.add("Target Height (m)", m_targetHeightMeters).getEntry();
    // --- --- --- DO NOT EDIT ABOVE --- --- ---
  }

  // Set a new target height (meters, closed-loop will move toward this
  public void setHeight(double targetMeters) {
// Implement this
  }

  public double getHeightMeters() {
    // Implement this
  }

  public boolean atTarget() {
    // Implement this
  }

  // Simple scoring methods
  public void scoreLow() {
    // Implement this
  }

  public void scoreMid() {
    // Implement this
  }

  public void scoreHigh() {
    // Implement this
  }

  public void update() {
    // Implement this
  }

  @Override
  public void periodic() {
    // Live tuning: read updated constants from Shuffleboard
    // Implement this



    // Allow target to be dragged via slider in simulation
    // Implement this

    // Run closed-loop control each scheduler loop
    // Implement this

  }

  @Override
  public void simulationPeriodic() {
    // Implement this
  }
}
