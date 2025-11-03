package Challenge;


//Add Phidgets Library
import com.phidget22.*;

public class Challenge {
  public static void main(String[] args) throws Exception {

      //Connect to wireless rover
      Net.addServer("", "192.168.100.1", 5661, "", 0);

      //Create
      DCMotor leftMotors = new DCMotor();
      DCMotor rightMotors = new DCMotor();
      DistanceSensor sonar = new DistanceSensor();

      //Address
      leftMotors.setChannel(0);
      rightMotors.setChannel(1);

      //Open
      leftMotors.open(5000);
      rightMotors.open(5000);
      sonar.open(5000);
      
      
      /**
       * delay for start
       */
      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
      
      
      //Wait
      Thread.sleep(3000);
      
      
      
      
      /**
       * Driving
       */
      
      //Move forward at full speed
      leftMotors.setTargetVelocity(0.5);
      rightMotors.setTargetVelocity(0.5);

      //Wait
      Thread.sleep(3000);

      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
      
      
      //Wait
      Thread.sleep(800);
      
      
      //Turn in one direction
      leftMotors.setTargetVelocity(1);
      rightMotors.setTargetVelocity(-1);

      //Wait
      Thread.sleep(580);
      
      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
     
      
      //Wait
      Thread.sleep(1000);
      
      
      
      
      
      //Move forward at full speed
      leftMotors.setTargetVelocity(0.5);
      rightMotors.setTargetVelocity(0.5);

      //Wait
      Thread.sleep(2900);

      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
      
      
      //Wait
      Thread.sleep(800);
      
      
      //Turn in one direction
      leftMotors.setTargetVelocity(1);
      rightMotors.setTargetVelocity(-1);

      //Wait
      Thread.sleep(590);
      
      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
     
      
      //Wait
      Thread.sleep(1000);
      
      
      
      
      
      
      //Move forward at full speed
      leftMotors.setTargetVelocity(0.5);
      rightMotors.setTargetVelocity(0.5);

      //Wait
      Thread.sleep(3000);

      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
      
      
      //Wait
      Thread.sleep(800);
      
      
      //Turn in one direction
      leftMotors.setTargetVelocity(1);
      rightMotors.setTargetVelocity(-1);

      //Wait
      Thread.sleep(580);
      
      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
     
      
      //Wait
      Thread.sleep(1000);
      
      
      
      
      
      //Move forward at full speed
      leftMotors.setTargetVelocity(0.5);
      rightMotors.setTargetVelocity(0.5);

      //Wait
      Thread.sleep(2900);

      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
      
      
      //Wait
      Thread.sleep(800);
      
      
      //Turn in one direction
      leftMotors.setTargetVelocity(1);
      rightMotors.setTargetVelocity(-1);

      //Wait
      Thread.sleep(590);
      
      //Stop motors
      leftMotors.setTargetVelocity(0);
      rightMotors.setTargetVelocity(0);
     
      
      //Wait
      Thread.sleep(1000);
      
      
      

      while (true) {

          System.out.println("Distance: " + sonar.getDistance() + " mm");
          
          if (sonar.getDistance() < 200) {
              //Object detected! Stop motors
              leftMotors.setTargetVelocity(0);
              rightMotors.setTargetVelocity(0);
              Thread.sleep(1000);
              //Turn in one direction
              leftMotors.setTargetVelocity(1);
              rightMotors.setTargetVelocity(-1);

              //Wait
              Thread.sleep(900);
              //Object detected! Stop motors
              leftMotors.setTargetVelocity(0);
              rightMotors.setTargetVelocity(0);
              Thread.sleep(100000);
              
          } else {
              //Move forward slowly (25% max speed)
              leftMotors.setTargetVelocity(0.25);
              rightMotors.setTargetVelocity(0.25);
          }

          //Wait for 250milliseconds
          Thread.sleep(250);
      }
  }
}
