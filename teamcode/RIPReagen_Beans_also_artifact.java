package org.firstinspires.ftc.teamcode;
 
 import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
 import com.qualcomm.robotcore.hardware.CRServo;
 import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
 import com.qualcomm.robotcore.hardware.DcMotor;
 import com.qualcomm.robotcore.hardware.Servo;
 
 @TeleOp(name = "Original Code")
 public class RIPReagen_Beans_also_artifact extends LinearOpMode {
 
   private DcMotor LeftRear;
   private DcMotor LeftFront;
   private DcMotor RightFront;
   private DcMotor RightRear;
   private CRServo intake;
   private CRServo conveyor;
   private CRServo shooter; 
   private DcMotor shooter_motor;
  
   double Rotational_Force;
   double Speed_Multiplier_2_0;
   //boolean Trigger_value = gamepad1.right_trigger > 0.05;
 
   /**
    * This function is executed when this OpMode is selected from the Driver Station.
    */
   @Override
   public 
   void runOpMode() {
     LeftRear = hardwareMap.get(DcMotor.class, "Left Rear");
     LeftFront = hardwareMap.get(DcMotor.class, "Left Front");
     RightFront = hardwareMap.get(DcMotor.class, "Right Front");
     RightRear = hardwareMap.get(DcMotor.class, "Right Rear");
     intake = hardwareMap.get(CRServo.class, "intake");
     conveyor = hardwareMap.get(CRServo.class, "conveyor"); 
     shooter = hardwareMap.get(CRServo.class, "shooter");
     shooter_motor = hardwareMap.get(DcMotor.class, "shooter motor");
     
     LeftRear.setDirection(DcMotor.Direction.REVERSE);
     RightFront.setDirection(DcMotor.Direction.REVERSE);
     // Put initialization blocks here.
     waitForStart();
     if (opModeIsActive()) {
     //   Put run blocks here.
       Rotational_Force = 0.55;
       Speed_Multiplier_2_0 = 1;
       while (opModeIsActive()) {
        
         Ball_Shoot();
         //Conveyor_intake();
         Ball_intake();
         Shooter_charge();
         Dual_out();
         power_down();
         intake();
         Rotation_Speed();
         Movement();
       }
     }
   }

   // ----------------- DRIVER CONTROLS (GAMEPAD 1)

   /**
    * Drives the robot
    */
   private void Movement() {
     float X_Left_Right;
     float Y_Forward_Backwards;
     float Rotate_Robot;
 
     X_Left_Right = gamepad1.left_stick_x;
     Y_Forward_Backwards = gamepad1.left_stick_y;
     Rotate_Robot = gamepad1.right_stick_x;
     LeftFront.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards + X_Left_Right) + Rotational_Force * Rotate_Robot));
     LeftRear.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards - X_Left_Right) + Rotational_Force * Rotate_Robot));
     RightFront.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards - X_Left_Right) - Rotational_Force * Rotate_Robot));
     RightRear.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards + X_Left_Right) - Rotational_Force * Rotate_Robot));
   }
 
   /**
    * Changes the speed at which the robot rotates
    */
  private void Rotation_Speed() {
    if (gamepad1.right_bumper) {
     Rotational_Force += 0.05;
    } else if (gamepad1.left_bumper) {
     Rotational_Force += -0.05;
    }
   if (0.3 >= Rotational_Force) {
    Rotational_Force = 0.3;
   }
  }
 
   /**
    * Shoots the Ball
    */
  private void Ball_Shoot() {
   if (gamepad1.x) {
    shooter.setPower(1);
   }
   shooter.setPower(0);
  }
   
 
  // ----------------- OPERATOR CONTROLS (GAMEPAD 2)

  
  /**
    * Charges the Shooter
    */
  private void Shooter_charge() {
  if (gamepad2.x){
    shooter_motor.setPower(.7);
   }
   else
    shooter_motor.setPower(0);
  }
   
   private void power_down() {
  if (gamepad2.right_trigger >.9){
    shooter_motor.setPower(-1);
    
   }
   else
    shooter_motor.setPower(0);
  }
 /**
    * Intakes balls via the conveyor
    */ 
 private void intake() {
   if (gamepad2.a) {
    conveyor.setPower(-1);
    intake.setPower(1);
   }
   else
    conveyor.setPower(0);
    intake.setPower(0);
  }
     /**
    * Intakes balls
    */ 
  private void Ball_intake() {
   if (gamepad2.y) {
    intake.setPower(1);
   }
  else
    intake.setPower(0);
  }
  
  private void Dual_out() {
   if (gamepad2.b){
  
    intake.setPower(-1);
    conveyor.setPower(1);
    
  
  
  
    }
   }
 }
