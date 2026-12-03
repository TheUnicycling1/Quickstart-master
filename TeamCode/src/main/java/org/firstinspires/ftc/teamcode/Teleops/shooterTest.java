package org.firstinspires.ftc.teamcode.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.intake;
import org.firstinspires.ftc.teamcode.Subsystems.shooter;
import org.firstinspires.ftc.teamcode.Util.PIDController;

@TeleOp(name = "Shooter Test")
public class shooterTest extends OpMode {

    shooter shooter;
    PIDController outtakePID;
    final double outtakekp = 0.5;
    double disShootPower = 1600;

    @Override
    public void init() {
        shooter = new shooter(hardwareMap);
        outtakePID = new PIDController(outtakekp);

    }

    @Override
    public void loop() {
        if(gamepad1.right_trigger_pressed){
            shooter.runMotor(outtakePID.calculate(disShootPower, shooter.getRPM()));
        }
        else {
            shooter.stopMotor();
        }

    }
}

