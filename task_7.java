package workshop_4;

public class task_7 {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);

            System.out.println(numbers[5]);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Cannot divide by zero.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception: Invalid array index.");

        } catch (Exception e) {
            System.out.println("Some other exception occurred.");
        }

        System.out.println("Program continues...");
    }
}