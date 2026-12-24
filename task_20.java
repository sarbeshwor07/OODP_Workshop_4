package workshop_4;

public class task_20 {
    public static void main(String[] args) {

        try {
            try {
                int result = 10 / 0;

            } catch (ArithmeticException e) {
                throw new Exception("Calculation failed.", e);
            }

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}