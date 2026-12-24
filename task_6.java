package workshop_4;

import java.util.Scanner;

//Custom Exception
class NegativeNumberException extends Exception {
 public NegativeNumberException(String message) {
     super(message);
 }
}

public class task_6 {
 public static void main(String[] args) {

     Scanner input = new Scanner(System.in);

     System.out.print("Enter a number: ");
     int number = input.nextInt();

     try {
         if (number < 0) {
             throw new NegativeNumberException("Negative numbers are not allowed.");
         }

         System.out.println("Number: " + number);

     } catch (NegativeNumberException e) {
         System.out.println("Exception: " + e.getMessage());
     }

     input.close();
 }
}