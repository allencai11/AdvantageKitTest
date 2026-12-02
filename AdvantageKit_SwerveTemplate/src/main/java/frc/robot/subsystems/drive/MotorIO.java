package frc.robot.subsystems.drive;

import org.littletonrobotics.junction.AutoLog;

public interface MotorIO {
  @AutoLog
  public static class MotorIOInputs {
    public double positionDeg = 0;
    public double appliedVolts = 0;
    public double currentAmps = 0;
    public double rpm = 0;
  }

  public default void updateInputs(MotorIOInputs inputs) {}

  public default void setVoltage(double volts) {}
}
