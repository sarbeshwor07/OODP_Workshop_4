package workshop_4;

import java.util.Scanner;

public class task_24 {

    // Simulates fetching a student record
    static int getMarks(int studentId) {
        int[] marks = {85, 92, 78, 55, 100};

        // This would crash the program without exception handling
        return marks[studentId];
    }

    // Simulates a division operation
    static double calculateAverage(int total, int count) {
        // This would crash the program without exception handling
        return total / count;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Student Marks System ===");

        // Demonstration 1: ArrayIndexOutOfBoundsException
        System.out.print("Enter student ID (0-4): ");
        int id = input.nextInt();

        try {
            int marks = getMarks(id);
            System.out.println("Marks for student " + id + ": " + marks);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Reliability: Invalid student ID. No such record exists.");
            System.out.println("Program continues instead of crashing.");
        }

        // Demonstration 2: ArithmeticException
        System.out.print("\nEnter total marks: ");
        int total = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjects = input.nextInt();

        try {
            double avg = calculateAverage(total, subjects);
            System.out.println("Average marks: " + avg);

        } catch (ArithmeticException e) {
            System.out.println("Reliability: Cannot divide by zero. Number of subjects must be greater than 0.");
            System.out.println("Program continues instead of crashing.");
        }

        // Demonstration 3: NumberFormatException (flow control)
        System.out.print("\nEnter a numeric grade: ");
        String gradeInput = input.next();

        try {
            int grade = Integer.parseInt(gradeInput);
            System.out.println("Grade entered: " + grade);

            if (grade >= 90) {
                System.out.println("Result: Distinction");
            } else if (grade >= 50) {
                System.out.println("Result: Pass");
            } else {
                System.out.println("Result: Fail");
            }

        } catch (NumberFormatException e) {
            System.out.println("Flow Control: '" + gradeInput + "' is not a valid number. Skipping grade evaluation.");
        }

        System.out.println("\nProgram completed successfully — exception handling ensured reliability throughout.");
        input.close();
    }
}