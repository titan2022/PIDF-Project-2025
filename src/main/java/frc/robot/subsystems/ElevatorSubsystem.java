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
import frc.robot.Robot;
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

  private double lastOutputVolts = 0.0;
  private double lastError = 0.0;

  private final PWMTalonFX motor = new PWMTalonFX(ElevatorConstants.kMotorPort);
  private final Encoder encoder = new Encoder(ElevatorConstants.kEncoderChannelA, ElevatorConstants.kEncoderChannelB);

  private final PIDController pid = new PIDController(ElevatorConstants.kP, ElevatorConstants.kI, ElevatorConstants.kD);
  private ElevatorFeedforward ff = new ElevatorFeedforward(ElevatorConstants.kS, ElevatorConstants.kG, ElevatorConstants.kV);
   
  private double m_targetHeightMeters;

  public ElevatorSubsystem() {
    // Implement the rest
    encoder.setDistancePerPulse(ElevatorConstants.kEncoderDistancePerPulse);
    pid.setTolerance(ElevatorConstants.kHeightToleranceMeters);
    pid.setIntegratorRange(-0.5, 0.5);
    m_targetHeightMeters = getHeightMeters();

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
      m_encoderSim = new EncoderSim(encoder);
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
    m_targetHeightMeters = targetMeters;
    m_targetHeightEntry.setDouble(targetMeters);
  }

  public double getHeightMeters() {
    if (RobotBase.isReal()) {
      return encoder.getDistance();
    } else if (m_elevatorSim != null) {
      return m_elevatorSim.getPositionMeters();
    } else {
      return encoder.getDistance();
    }
  }

  public boolean atTarget() {
    return pid.atSetpoint();
  }

  // Simple scoring methods
  public void scoreLow() {
    // Implement this
    setHeight(ElevatorConstants.kLowHeightMeters);
  }

  public void scoreMid() {
    // Implement this
    setHeight(ElevatorConstants.kMidHeightMeters);
  }

  public void scoreHigh() {
    // Implement this
    setHeight(ElevatorConstants.kHighHeightMeters);
  }

  public void update() {
    // Implement this
    double currentHeight = getHeightMeters();

    m_targetHeightMeters = MathUtil.clamp(m_targetHeightMeters, ElevatorConstants.kMinHeightMeters, ElevatorConstants.kMaxHeightMeters);
    double ffVolts = ff.calculate(0.0);
    double pidVolts = pid.calculate(currentHeight, m_targetHeightMeters);
    double volts = MathUtil.clamp(ffVolts+pidVolts, -ElevatorConstants.kMaxVoltage, ElevatorConstants.kMaxVoltage);
    motor.setVoltage(volts);
    m_elevatorLigament.setLength(currentHeight);

    lastOutputVolts = volts;
    lastError = m_targetHeightMeters - currentHeight;
  }

  @Override
  public void periodic() {
    // Live tuning: read updated constants from Shuffleboard
    // Implement this

    pid.setP(m_kPEntry.getDouble(pid.getP()));
    pid.setI(m_kIEntry.getDouble(pid.getI()));
    pid.setD(m_kDEntry.getDouble(pid.getD()));

    double ks = m_kSEntry.getDouble(ElevatorConstants.kS);
    double kg = m_kGEntry.getDouble(ElevatorConstants.kG);
    double kv = m_kVEntry.getDouble(ElevatorConstants.kV);
    ff = new ElevatorFeedforward(ks, kg, kv);

    update();
    SmartDashboard.putNumber("Elevator/HeightMeters", getHeightMeters());
    SmartDashboard.putNumber("Elevator/TargetMeters", m_targetHeightMeters);
    SmartDashboard.putNumber("Elevator/ErrorMeters", lastError);
    SmartDashboard.putNumber("Elevator/OutputVolts", lastOutputVolts);




    // Allow target to be dragged via slider in simulation
    // Implement this

    // Run closed-loop control each scheduler loop
    // Implement this

  }

  @Override
  public void simulationPeriodic() {
    // Implement this

    double motorVolts = motor.get() * RobotController.getBatteryVoltage();
    m_elevatorSim.setInput(motorVolts);
    m_elevatorSim.update(0.02);

    m_encoderSim.setDistance(m_elevatorSim.getPositionMeters());
    m_encoderSim.setRate(m_elevatorSim.getVelocityMetersPerSecond());
  }
}
