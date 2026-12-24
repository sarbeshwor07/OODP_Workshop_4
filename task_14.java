package workshop_4;

public class task_14 {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);

            System.out.println(numbers[5]);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception occurred: " + e);
        }

        System.out.println("Program continues...");
    }
}