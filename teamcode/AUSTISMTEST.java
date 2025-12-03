 package org.firstinspires.ftc.teamcode;
 
 import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
 import com.qualcomm.robotcore.hardware.DcMotorEx;
 import com.qualcomm.robotcore.hardware.CRServo;
 import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
 import com.qualcomm.robotcore.hardware.DcMotor;
 import com.qualcomm.robotcore.hardware.Servo;
 
 @TeleOp(name = "DO_NOT_USE_tismtest")
 public class AUSTISMTEST extends LinearOpMode { 
 private DcMotor LeftRear;
 private DcMotor LeftFront;
 private DcMotor RightFront;
 private DcMotor RightRear;
 private CRServo intake;
 private CRServo conveyor;
 private CRServo shooter; 
 private DcMotorEx shooter_motor;
 
 double Rotational_Force;
 double Speed_Multiplier_2_0;
 boolean Trigger_value;
 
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
  try {
    shooter_motor = hardwareMap.get(DcMotorEx.class, "shooter motor");
    // configure encoder/velocity reading and safe zero-power behavior
    shooter_motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    shooter_motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
  } catch (IllegalArgumentException e) {
    telemetry.addData("Init Error", "shooter motor not found: %s", e.getMessage());
    telemetry.update();
    shooter_motor = null;
  }


   
   LeftRear.setDirection(DcMotor.Direction.REVERSE);
   RightFront.setDirection(DcMotor.Direction.REVERSE);
   shooter.setDirection(DcMotor.Direction.REVERSE);
    //Put initialization blocks here.
    
   waitForStart();
   if (opModeIsActive()) {
      //Put run blocks here.
     Rotational_Force = 0.55;
     Speed_Multiplier_2_0 = 1;
     while (opModeIsActive()) {
      
       Rotation_Speed();
       Movement();
       intake();
       shooterservo();
       outake();
       chargeup();
       farshoot();
     }
   }
 }
 
  //----------------- DRIVER CONTROLS (GAMEPAD 1)
 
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
 
 
 
 
  //----------------- OPERATOR CONTROLS (GAMEPAD 2)
 
 
 private void shooterservo() {
   if (gamepad2.right_trigger >.9){
    
    shooter.setPower(0.9);
    
  }
 else{
 shooter.setPower(0);
 if (shooter_motor != null) shooter_motor.setPower(0);
 conveyor.setPower(0);
 }
 }
 
 
 private void intake() {
 if (gamepad2.b){
 intake.setPower(1.0);
 conveyor.setPower(-1.0);}
 
 else{ intake.setPower(0);
 conveyor.setPower(0); }
 }
 
 private void outake() {
 if (gamepad2.a){
 intake.setPower(-1.0);
 conveyor.setPower(1.0);}
 else{
 intake.setPower(0);
 conveyor.setPower(0);
 }
 }
 
 private void chargeup() {
 if (gamepad2.left_trigger >.9){
  if (shooter_motor != null) shooter_motor.setPower(-0.8);
 }
 else if (shooter_motor != null) shooter_motor.setPower(0);
 }
 private void farshoot() {
 if (gamepad2.left_bumper){
 if (shooter_motor != null) shooter_motor.setPower(-1);
 }
 else if (shooter_motor != null) shooter_motor.setPower(0);

 if (shooter_motor != null) {
   telemetry.addData("Shooter RPM", "%.0f", shooter_motor.getVelocity()*60/537.6);
   telemetry.addData("Raw ticks/sec", "%.0f", shooter_motor.getVelocity());
 } else {
   telemetry.addData("Shooter RPM", "motor missing");
   telemetry.addData("Raw ticks/sec", "motor missing");
 }
 }
 }
 
 