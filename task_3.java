package workshop_4;



public class task_3 {
    public static void main(String[] args) {

        // Throwable
        // Throwable is the parent class of Exception and Error.

        // 1. Exception
        // Exception represents problems that can be handled.

        // Checked Exception
        // Example: IOException
        // It is checked at compile time.

        // Unchecked Exception
        // Example: RuntimeException
        // It occurs during program execution.

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("RuntimeException: ArithmeticException");
        }

        // 2. Error
        // Error represents serious problems related to JVM or system.

        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("Error: StackOverflowError");
        }
    }

    public static void recursiveMethod() {
        recursiveMethod();
    }
}