package frc.robot.subsystems.drive;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;

public class MotorIOSim implements MotorIO {
  private final DCMotorSim motorSim =
      new DCMotorSim(
          LinearSystemId.createDCMotorSystem(DCMotor.getKrakenX44(1), 0.004, 1),
          DCMotor.getKrakenX44(1));

  private double m_appliedVolts;

  @Override
  public void updateInputs(MotorIOInputs inputs) {
    motorSim.setInputVoltage(m_appliedVolts);
    motorSim.update(.02);

    inputs.positionDeg = (motorSim.getAngularPositionRad() * 180 / Math.PI) % 360;
    inputs.appliedVolts = m_appliedVolts;
    inputs.currentAmps = motorSim.getCurrentDrawAmps();
    inputs.rpm = motorSim.getAngularVelocityRPM();
  }

  @Override
  public void setVoltage(double volts) {
    m_appliedVolts = MathUtil.clamp(volts, -12, 12);
  }
}
