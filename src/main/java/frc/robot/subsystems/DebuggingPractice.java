package frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;
import au.grapplerobotics.LaserCan;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
public class DebuggingPractice extends SubsystemBase {

    // Never ever organize your code like this. Keep all your variables on top ALWAYS with a CONSTRUCTOR!
    // For extra practice try and fix this code directly :)

  // Problem 1
  LaserCan laserCan = new LaserCan(0);
  public boolean hasPiece() {
    LaserCan.Measurement measurement = laserCan.getMeasurement();
    if (measurement == null){
        return false;
    }
    return measurement.distance_mm > 75;
  }

  // Problem 2
  private final TalonFX intakeMotor = new TalonFX(1);
  public Command intake() {
    return run(()->{
        if (hasPiece()){
            intakeMotor.stopMotor();
        }
        intakeMotor.set(0.7);
    });
  }

  // Problem 3
  private final TalonFX armMotor = new TalonFX(2);
  public Command moveTo(double target) {
    return run(() -> {
        double current = armMotor.getPosition().getValueAsDouble();
        if (current < target){
            armMotor.set(0.3);
        } else if (current > target){
            armMotor.set(-0.3);
        }
    });
  }
}
