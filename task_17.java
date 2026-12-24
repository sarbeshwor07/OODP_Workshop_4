package workshop_4;

//Custom Checked Exception
class InvalidNumberException extends Exception {

 public InvalidNumberException(String message) {
     super(message);
 }
}

public class task_17 {
 public static void main(String[] args) {

     // Checked Exception
     try {
         int number = -5;

         if (number < 0) {
             throw new InvalidNumberException("Number cannot be negative.");
         }

         System.out.println("Number: " + number);

     } catch (InvalidNumberException e) {
         System.out.println("Checked Exception: " + e.getMessage());
     }

     // Unchecked Exception
     try {
         int result = 10 / 0;
         System.out.println("Result: " + result);

     } catch (ArithmeticException e) {
         System.out.println("Unchecked Exception: Cannot divide by zero.");
     }
 }
}