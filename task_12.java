package workshop_4;

public class task_12 {

    public static void main(String[] args) {

        System.out.println("Return from try block:");
        System.out.println("Result: " + testTry());

        System.out.println();

        System.out.println("Return from catch block:");
        System.out.println("Result: " + testCatch());
    }

    public static int testTry() {
        try {
            System.out.println("Inside try block.");
            return 10;

        } finally {
            System.out.println("Finally block executed.");
        }
    }

    public static int testCatch() {
        try {
            int result = 10 / 0;
            return result;

        } catch (ArithmeticException e) {
            System.out.println("Inside catch block.");
            return 20;

        } finally {
            System.out.println("Finally block executed.");
        }
    }
}