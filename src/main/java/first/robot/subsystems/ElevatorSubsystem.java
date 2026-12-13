package first.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionDutyCycle;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.signals.NeutralModeValue;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.SubsystemBase;

import first.robot.Constants.ElevatorConstants;

public class ElevatorSubsystem extends SubsystemBase {
    private final TalonFX elevatorMotorLeft;
    private final TalonFX elevatorMotorRight;
    private final DutyCycleOut duty = new DutyCycleOut(0);
    private final PositionDutyCycle pos = new PositionDutyCycle(0);
    private final PositionVoltage positionRequest = new PositionVoltage(0);

    public ElevatorSubsystem() {
        elevatorMotorLeft = new TalonFX(ElevatorConstants.ELEVATOR_MOTOR_LEFT_ID, new CANBus("rio"));
        elevatorMotorRight = new TalonFX(ElevatorConstants.ELEVATOR_MOTOR_RIGHT_ID, new CANBus("rio"));

        TalonFXConfiguration elevatorConfig = new TalonFXConfiguration();
        elevatorConfig.Slot0.kP = 4; // placeholder value
        elevatorConfig.Slot0.kI = 0; // placeholder value
        elevatorConfig.Slot0.kD = 0; // placeholder value
        elevatorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        elevatorConfig.CurrentLimits.StatorCurrentLimit = 60; // placeholder value
        elevatorConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        elevatorConfig.CurrentLimits.SupplyCurrentLimit = 70; // placeholder value

        elevatorMotorLeft.getConfigurator().apply(elevatorConfig);
        elevatorMotorLeft.configNeutralMode(NeutralModeValue.Brake);
        elevatorMotorRight.getConfigurator().apply(elevatorConfig);
        elevatorMotorRight.configNeutralMode(NeutralModeValue.Brake);
    }

    // Elevator Up/Down methods

    public void runElevator(double speed) {
      elevatorMotorLeft.setControl(duty.withOutput(speed));
      elevatorMotorRight.setControl(duty.withOutput(-speed));
    }

    public void elevatorUp() {
        elevatorMotorLeft.setControl(pos.withPosition(ElevatorConstants.ELEVATOR_UP).withEnableFOC(true));
        elevatorMotorRight.setControl(pos.withPosition(-ElevatorConstants.ELEVATOR_UP).withEnableFOC(true));
    }

    public void elevatorUpWithSpeed(double speed) {
        elevatorMotorLeft.setControl(pos.withPosition(ElevatorConstants.ELEVATOR_UP).withVelocity(speed).withEnableFOC(true));
        elevatorMotorRight.setControl(pos.withPosition(-ElevatorConstants.ELEVATOR_UP).withVelocity(-speed).withEnableFOC(true));
    }

    public void elevatorDown() {
        elevatorMotorLeft.setControl(pos.withPosition(ElevatorConstants.ELEVATOR_DOWN).withEnableFOC(true));
        elevatorMotorRight.setControl(pos.withPosition(-ElevatorConstants.ELEVATOR_DOWN).withEnableFOC(true));
    }

    public void elevatorDownWithSpeed(double speed) {
        elevatorMotorLeft.setControl(pos.withPosition(ElevatorConstants.ELEVATOR_DOWN).withVelocity(speed).withEnableFOC(true));
        elevatorMotorRight.setControl(pos.withPosition(-ElevatorConstants.ELEVATOR_DOWN).withVelocity(-speed).withEnableFOC(true));
    }

    public boolean atTarget(double position) {
        double currentLeft = elevatorMotorLeft.getPosition().getValueAsDouble();
        double currentRight = elevatorMotorRight.getPosition().getValueAsDouble();

        double errorLeft = Math.abs(position - currentLeft);
        double errorRight = Math.abs(-position - currentRight);
        
        return errorLeft < 0.1 || errorRight < 0.1;
    }

    // Commands

    public Command runElevatorUp() {
        return Commands.run(() -> elevatorUp(), this).until(() -> atTarget(ElevatorConstants.ELEVATOR_UP)).finallyDo(() -> stopElevator());
    }

    public Command runElevatorDown() {
        return Commands.run(() -> elevatorDown(), this).until(() -> atTarget(ElevatorConstants.ELEVATOR_DOWN)).finallyDo(() -> stopElevator());
    }

    public Command slowElevatorDown() {
        return Commands.run(() -> elevatorDownWithSpeed(0.05), this).until(() -> atTarget(ElevatorConstants.ELEVATOR_DOWN)).finallyDo(() -> stopElevator());
    }
    
    public Command resetElevatorUp() {
        return Commands.runOnce(() -> resetElevatorPosition(ElevatorConstants.ELEVATOR_UP, -ElevatorConstants.ELEVATOR_UP), this);
    }

    public Command resetElevatorDown() {
        return Commands.runOnce(() -> resetElevatorPosition(ElevatorConstants.ELEVATOR_DOWN, -ElevatorConstants.ELEVATOR_DOWN), this);
    }

    // Other functions

    public void stopAll() {
        elevatorMotorLeft.setControl(duty.withOutput(0));
        elevatorMotorRight.setControl(duty.withOutput(0));
        // Put other motors here if needed
    }

    public void stopElevator() {
        elevatorMotorLeft.setControl(duty.withOutput(0));
        elevatorMotorRight.setControl(duty.withOutput(0));
    }

    public void resetElevatorPosition(double positionLeft, double positionRight) {
        elevatorMotorLeft.setControl(duty.withOutput(0));
        elevatorMotorRight.setControl(duty.withOutput(0));
        elevatorMotorLeft.setPosition(positionLeft);
        elevatorMotorRight.setPosition(positionRight);
    }

    @Override
    public void periodic() {
        // SmartDashboard.putNumber("Elevator Position Left", elevatorMotorLeft.getPosition().getValueAsDouble());
        // SmartDashboard.putNumber("Elevator Position Right", elevatorMotorRight.getPosition().getValueAsDouble());
    }
}