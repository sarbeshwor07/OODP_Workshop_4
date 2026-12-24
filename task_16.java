package workshop_4;

public class task_16 {
    public static void main(String[] args) {

        try {
            divideNumbers();

        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main method.");
        }
    }

    public static void divideNumbers() {

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Exception caught in divideNumbers method.");

            throw e;
        }
    }
}