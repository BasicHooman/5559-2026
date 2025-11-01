package org.firstinspires.ftc.teamcode;
 
 import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
 import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
 import com.qualcomm.robotcore.hardware.DcMotor;
 import com.qualcomm.robotcore.hardware.Servo;
 
 @TeleOp(name = "artifact_test")
 public class RIPReagen_Beans_also_artifact extends LinearOpMode {
 
   private DcMotor LeftRear;
   private DcMotor LeftFront;
   private DcMotor RightFront;
   private DcMotor RightRear;
   private Servo conveyor;
 
   double Rotational_Force;
   double Speed_Multiplier_2_0;
 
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
     conveyor = hardwareMap.get(Servo.class, "conveyor");

 
     LeftRear.setDirection(DcMotor.Direction.REVERSE);
     LeftFront.setDirection(DcMotor.Direction.REVERSE);
     // Put initialization blocks here.
     waitForStart();
     if (opModeIsActive()) {
     //   Put run blocks here.
       Rotational_Force = 0.55;
       Speed_Multiplier_2_0 = 1;
       while (opModeIsActive()) {
        
         Ball_Shoot();
         Speed_Control();
         Rotation_Speed();
         Movement();
       }
     }
   }
 
   /**
    * Describe this function...
    */
   private void Movement() {
     float X_Left_Right;
     float Y_Forward_Backwards;
     float Rotate_Robot;
 
     X_Left_Right = gamepad1.left_stick_x;
     Y_Forward_Backwards = -gamepad1.left_stick_y;
     Rotate_Robot = gamepad1.right_stick_x;
     LeftFront.setPower(Speed_Multiplier_2_0 * (Y_Forward_Backwards + X_Left_Right + Rotational_Force * Rotate_Robot));
     LeftRear.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards - X_Left_Right) + Rotational_Force * Rotate_Robot));
     RightFront.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards - X_Left_Right) - Rotational_Force * Rotate_Robot));
     RightRear.setPower(Speed_Multiplier_2_0 * ((Y_Forward_Backwards + X_Left_Right) - Rotational_Force * Rotate_Robot));
   }
 
   /**
    * Describe this function...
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
    * Describe this function...
    */
   private void Ball_Shoot() {
    if (gamepad1.x) {
      telemetry.addData("pov, you regret your life choices: ", "ooommmmmggggg!!!");
      telemetry.update();
      conveyor.setPosition(67);
    }
    //conveyor.setPower(0);
   }
 
   /**
    * Describe this function...
    */
   private void Speed_Control() {
     if (gamepad1.a) {
       Speed_Multiplier_2_0 = 0.6;
     } else if (gamepad1.b) {
       Speed_Multiplier_2_0 = 0.75;
     } else if (gamepad1.y) {
       Speed_Multiplier_2_0 = 0.6;
     } else if (gamepad1.x) {
       Speed_Multiplier_2_0 = 0.75;
     }
   }
    }