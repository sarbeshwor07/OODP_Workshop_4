package workshop_4;

public class task_4 {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};
        String name = null;

        try {
            // ArithmeticException
            int result = 10 / 0;

            // ArrayIndexOutOfBoundsException
            System.out.println(numbers[5]);

            // NullPointerException
            System.out.println(name.length());

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Cannot divide by zero.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception: Invalid array index.");

        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception: Object has no value.");
        }

        System.out.println("Program continues...");
    }
}