package workshop_4;

public class task_11 {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Exception: Cannot divide by zero.");

        } finally {
            System.out.println("Finally block is executed.");
        }

        System.out.println("Program continues...");
    }
}