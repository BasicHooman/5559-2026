/*
Copyright 2025 FIRST Tech Challenge Team FTC

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
*/

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;


/**
 * This file contains a minimal example of a Linear "OpMode". An OpMode is a 'program' that runs
 * in either the autonomous or the TeleOp period of an FTC match. The names of OpModes appear on
 * the menu of the FTC Driver Station. When an selection is made from the menu, the corresponding
 * OpMode class is instantiated on the Robot Controller and executed.
 *
 * Remove the @Disabled annotation on the next line or two (if present) to add this OpMode to the
 * Driver Station OpMode list, or add a @Disabled annotation to prevent this OpMode from being
 * added to the Driver Station.
 */
@Autonomous

public class blue_back extends LinearOpMode {
    private DcMotor LeftFront;
    private DcMotor LeftRear;
    private DcMotor RightFront;
    private DcMotor RightRear;
    private CRServo intake;
    private CRServo conveyor;
    private CRServo shooter; 
    private DcMotor shooter_motor;
  
   double Rotational_Force;
   double Speed_Multiplier_2_0;
   


    @Override
    public void runOpMode() {
     LeftRear = hardwareMap.get(DcMotor.class, "Left Rear");
     LeftFront = hardwareMap.get(DcMotor.class, "Left Front");
     RightFront = hardwareMap.get(DcMotor.class, "Right Front");
     RightRear = hardwareMap.get(DcMotor.class, "Right Rear");
     intake = hardwareMap.get(CRServo.class, "intake");
     conveyor = hardwareMap.get(CRServo.class, "conveyor"); 
     shooter = hardwareMap.get(CRServo.class, "shooter");
     shooter_motor = hardwareMap.get(DcMotor.class, "shooter motor");
     LeftFront.setDirection(DcMotor.Direction.REVERSE);
     RightRear.setDirection(DcMotor.Direction.REVERSE);
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        // run until the end of the match (driver presses STOP)
        if (opModeIsActive()) {
            telemetry.addData("Status", "Running");
            telemetry.update();
            left_turn(150);
            sleep(900);
            movement(0);
            sleep(1000);
            Shooter_charge(3000);
            Ball_Shoot(10000);
            sleep(3000);
            right_turn(100);
            movement(100);
            sleep(30000);
            
        }
    }
    public void movement(double speed){
     LeftFront.setPower(speed);
     RightFront.setPower(speed);
     LeftRear.setPower(speed);
     RightRear.setPower(speed);
    }
    private void Rotation_Speed() {
        if (gamepad1.right_bumper) {
            Rotational_Force += 0.05;
    }   else if (gamepad1.left_bumper) {
            Rotational_Force += -0.05;
    }
        if (0.3 >= Rotational_Force) {
            Rotational_Force = 0.3;
   }
  }
 
   /**
    * Shoots the Ball
    */
  private void Ball_Shoot(long time) {
   conveyor.setPower(-1);
    shooter_motor.setPower(-.7);
    shooter.setPower(-1);
    intake.setPower(1);
    sleep(time);
    shooter_motor.setPower(0);
  conveyor.setPower(0);
  shooter.setPower(0);
  }
  
  
  private void right_turn(long time){
  RightFront.setPower(1);
  LeftRear.setPower(-1);
  sleep(time);
  RightFront.setPower(0);
  LeftRear.setPower(0);
}
private void left_turn(long time){
 LeftFront.setPower(1);
 RightRear.setPower(-1);
}
  // ----------------- OPERATOR CONTROLS (GAMEPAD 2)

  
  /**
    * Charges the Shooter
    */
  private void Shooter_charge(long time) {
  
    shooter_motor.setPower(-.8);
    sleep(time);
   
    shooter_motor.setPower(-0.0);
  }

   
   private void power_down(long time) {
  
    shooter_motor.setPower(-.3);
    sleep(time);
   
    shooter_motor.setPower(0);
  }
 /**
    * Intakes balls via the conveyor
    */ 
 private void intake(long time) {
   
    conveyor.setPower(.6);
    intake.setPower(-.6);
    sleep(time);
   
    conveyor.setPower(0);
    intake.setPower(0);
  }
  
  
  private void Ball_intake(long time) {
   
    intake.setPower(1);
    sleep(time);
  
    intake.setPower(0);
  }
  
    private void Dual_out(long time) {
   
  
        intake.setPower(-1);
        conveyor.setPower(1);
        sleep(time);
  
        intake.setPower(0);
        conveyor.setPower(0);
    }
    private void gay_pepole_rotate(){
     RightFront.setPower(1);
     
     
    }
    
}
 

