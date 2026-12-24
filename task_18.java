package workshop_4;

import java.util.Scanner;

//Custom Exception
class InvalidAgeException extends Exception {

 public InvalidAgeException(String message) {
     super(message);
 }
}

public class task_18 {
 public static void main(String[] args) {

     Scanner input = new Scanner(System.in);

     System.out.print("Enter your age: ");
     int age = input.nextInt();

     try {
         if (age < 18) {
             throw new InvalidAgeException("Age must be 18 or above.");
         }

         System.out.println("You are eligible.");

     } catch (InvalidAgeException e) {
         System.out.println("Invalid Age: " + e.getMessage());
     }

     input.close();
 }
}