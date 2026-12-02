package frc.robot.subsystems.drive;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Motor extends SubsystemBase {
  private final MotorIO m_io;
  private final MotorIOInputsAutoLogged inputs = new MotorIOInputsAutoLogged();

  public Motor(MotorIO io) {
    m_io = io;
  }

  @Override
  public void periodic() {
    m_io.updateInputs(inputs);
    Logger.processInputs("Motor", inputs);
  }

  public void setMotorVoltage(double volts) {
    Logger.recordOutput("Motor/CommandedVolts", volts);
    m_io.setVoltage(volts);
  }
}
