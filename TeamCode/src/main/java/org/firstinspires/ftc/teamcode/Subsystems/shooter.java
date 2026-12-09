package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class shooter {
    private final DcMotorEx ShooterMotor;
    private final Servo BlockerServo;
    private final double power = 1;
    private final double ticksPer = 28;


    public shooter(HardwareMap hardwareMap) {
        ShooterMotor = hardwareMap.get(DcMotorEx.class,"shooterMotor");
        BlockerServo = hardwareMap.get(Servo.class,"blockerServo");
        ShooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void runMotor(double pow){
        ShooterMotor.setPower(pow);
    }

    public Command stopMotorAuto() {
        runMotor(0);
        BlockerServo.setPosition(1);
        return null;
    }

    public void stopMotor() {
        runMotor(0);
        BlockerServo.setPosition(0.5);
    }

    public Command outtakeAuto(){
        runMotor(power);
        BlockerServo.setPosition(1);
        return null;
    }

    public void outtake(){
        runMotor(power);
        BlockerServo.setPosition(1);
    }

    public void openBlocker(){
        BlockerServo.setPosition(1);
    }

    public void closeBlocker(){
        BlockerServo.setPosition(0.25);
    }

    public double getRPM(){
        return Math.abs((ShooterMotor.getVelocity()/ticksPer) * 60);
    }
}
