package workshop_4;

import java.io.FileReader;
import java.io.IOException;

public class task_5 {
    public static void main(String[] args) {

        // Checked Exception
        try {
            FileReader file = new FileReader("data.txt");
            System.out.println("File opened successfully.");
            file.close();

        } catch (IOException e) {
            System.out.println("Checked Exception: File not found.");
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