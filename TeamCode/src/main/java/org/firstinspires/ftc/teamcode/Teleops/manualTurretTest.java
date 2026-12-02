package org.firstinspires.ftc.teamcode.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.turret;

@TeleOp
public class manualTurretTest extends OpMode {

    turret turret = new turret(hardwareMap);

    @Override
    public void init() {
    }

    @Override
    public void loop() {
        if(gamepad1.left_bumper){
            turret.spinClock();
        }
        else if(gamepad1.right_bumper){
            turret.spinCounter();
        }
        else{
            turret.stopMotor();
        }
    }
}
