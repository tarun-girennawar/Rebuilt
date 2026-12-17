package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

import frc.lib.subsystem.BaseIO;
import frc.lib.subsystem.BaseInputClass;
import frc.lib.subsystem.IORefresher;

public interface IntakeIO extends BaseIO<IntakeIO.IntakeIOInputs>, IORefresher {
    @AutoLog
    public static class IntakeIOInputs extends BaseInputClass {
        public double motorRPS = 0.0;
        public double motorCurrentAmps = 0.0;
    }
    void setIntakeSpeed(double speed);
}

