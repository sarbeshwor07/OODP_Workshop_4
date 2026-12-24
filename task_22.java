package workshop_4;

import java.util.Scanner;

// First Custom Exception
class MultipleInvalidAgeException extends Exception {

    public MultipleInvalidAgeException(String message) {
        super(message);
    }
}

// Second Custom Exception
class MultipleInvalidMarksException extends Exception {

    public MultipleInvalidMarksException(String message) {
        super(message);
    }
}

public class task_22 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.print("Enter your age: ");
            int age = input.nextInt();

            System.out.print("Enter your marks: ");
            int marks = input.nextInt();

            if (age < 18) {
                throw new MultipleInvalidAgeException("Age must be 18 or above.");
            }

            if (marks < 0 || marks > 100) {
                throw new MultipleInvalidMarksException("Marks must be between 0 and 100.");
            }

            System.out.println("Age: " + age);
            System.out.println("Marks: " + marks);

        } catch (MultipleInvalidAgeException e) {

            System.out.println("Invalid Age: " + e.getMessage());

        } catch (MultipleInvalidMarksException e) {

            System.out.println("Invalid Marks: " + e.getMessage());

        }

        input.close();
    }
}