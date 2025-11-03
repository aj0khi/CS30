// Add Phidgets Library
import com.phidget22.*;
package SkillBuilder
public class Turn {
    public static void main(String[] args) throws Exception {
        // Connect to wireless rover
        Net.addServer("", "192.168.100.1", 5661, "", 0);

        // Create
        DCMotor leftMotors = new DCMotor();
        DCMotor rightMotors = new DCMotor();

        // Address
        leftMotors.setChannel(0);
        rightMotors.setChannel(1);

        // Open
        leftMotors.open(5000);
        rightMotors.open(5000);

        // Move forwards
        leftMotors.setTargetVelocity(1);
        rightMotors.setTargetVelocity(1);
        Thread.sleep(2000); // Adjust the sleep duration for appropriate forward distance

        // Stop motors
        leftMotors.setTargetVelocity(0);
        rightMotors.setTargetVelocity(0);
        Thread.sleep(500); // Short pause

        // Turn 180°
        leftMotors.setTargetVelocity(1);
        rightMotors.setTargetVelocity(-1);
        Thread.sleep(1000); // Adjust the sleep duration for a full 180° turn

        // Stop motors
        leftMotors.setTargetVelocity(0);
        rightMotors.setTargetVelocity(0);
        Thread.sleep(500); // Short pause

        // Move backwards (back to starting position)
        leftMotors.setTargetVelocity(-1);
        rightMotors.setTargetVelocity(-1);
        Thread.sleep(2000); // Adjust the sleep duration for appropriate backward distance

        // Stop motors
        leftMotors.setTargetVelocity(0);
        rightMotors.setTargetVelocity(0);
    }
}
