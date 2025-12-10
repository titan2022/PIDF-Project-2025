// YOU DO NOT NEED TO EDIT THIS FILE. 
// These are just semi-realistic constants that you can/should use for the robot

package frc.robot;

public final class Constants {

  public static final class ElevatorConstants {
    // Hardware
    public static final int kMotorPort = 0;
    public static final int kEncoderChannelA = 0;
    public static final int kEncoderChannelB = 1;

    // Geometry, mechanism
    public static final double kDrumRadiusMeters = 0.02;
    public static final double kCarriageMassKg = 4.0;
    public static final double kGearing = 10.0;
    public static final double kMinHeightMeters = 0.0;
    public static final double kMaxHeightMeters = 1.5;

    // PID gains
    public static final double kP = 20.0;
    public static final double kI = 0.0;
    public static final double kD = 0.0;

    // Feedforward gains
    public static final double kS = 0.0;
    public static final double kG = 0.4;
    public static final double kV = 3.0;

    public static final double kMaxVoltage = 12.0;

    // Scoring heights
    public static final double kLowHeightMeters = 0.3;
    public static final double kMidHeightMeters = 0.9;
    public static final double kHighHeightMeters = 1.4;

    public static final double kHeightToleranceMeters = 0.01;

    // Encoder config
    public static final int kEncoderCPR = 1024; 
    public static final double kEncoderDistancePerPulse =
        (2.0 * Math.PI * kDrumRadiusMeters) / (kEncoderCPR * kGearing);
  }

  public static final class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }
}
