package workshop_4;
public class task_1 {
    static void recurse() { recurse(); }

    public static void main(String[] args) {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception (recoverable): " + e);
        }

        try {
            recurse();
        } catch (StackOverflowError e) { // caught only for demonstration
            System.out.println("Error (serious JVM problem): " + e.getClass().getName());
        }
    }
}