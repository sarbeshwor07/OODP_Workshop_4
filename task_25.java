package workshop_4;

public class task_25 {

    // -------------------------------------------------------
    // Demonstrates 'throws': declares that this method may
    // throw a checked exception; the caller must handle it.
    // -------------------------------------------------------
    static void readFile(String filename) throws java.io.IOException {
        if (filename == null || filename.isEmpty()) {
            // 'throw' is used here to actually raise the exception
            throw new java.io.IOException("Filename cannot be empty.");
        }
        System.out.println("Reading file: " + filename);
    }

    // -------------------------------------------------------
    // Demonstrates 'throw': manually throws an unchecked
    // exception at runtime based on a condition.
    // 'throws' is NOT needed for unchecked exceptions.
    // -------------------------------------------------------
    static void setAge(int age) {
        if (age < 0 || age > 150) {
            // 'throw' explicitly raises the exception
            throw new IllegalArgumentException("Invalid age: " + age + ". Age must be between 0 and 150.");
        }
        System.out.println("Age set to: " + age);
    }

    // -------------------------------------------------------
    // Demonstrates 'throws' with a custom checked exception
    // -------------------------------------------------------
    static void checkScore(int score) throws Exception {
        if (score < 0 || score > 100) {
            throw new Exception("Score " + score + " is out of valid range (0-100).");
        }
        System.out.println("Score is valid: " + score);
    }

    public static void main(String[] args) {

        System.out.println("=== throw vs throws Demonstration ===\n");

        // --- Using 'throws': caller handles the checked exception ---
        System.out.println("-- readFile() uses 'throws IOException' --");
        try {
            readFile("report.txt");   // valid call
            readFile("");             // triggers throw inside the method
        } catch (java.io.IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }

        System.out.println();

        // --- Using 'throw': unchecked exception, no throws declaration needed ---
        System.out.println("-- setAge() uses 'throw' for unchecked exception --");
        try {
            setAge(25);    // valid
            setAge(-5);    // triggers throw
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        }

        System.out.println();

        // --- Combined: 'throws' in signature, 'throw' inside body ---
        System.out.println("-- checkScore() uses both 'throw' (body) and 'throws' (signature) --");
        try {
            checkScore(85);   // valid
            checkScore(110);  // triggers throw
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        System.out.println("\n=== Key Difference ===");
        System.out.println("'throw'  : used INSIDE a method to actually raise an exception.");
        System.out.println("'throws' : used in a method SIGNATURE to declare it may throw a checked exception.");
    }
}