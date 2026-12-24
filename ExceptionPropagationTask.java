package workshop_4;

import java.io.FileReader;
import java.io.IOException;

public class ExceptionPropagationTask {
    public static void main(String[] args) {

        try {
            method1();
            System.out.println("File read successfully.");

        } catch (IOException e) {
            System.out.println("Exception handled in main method.");
        }
    }

    public static void method1() throws IOException {
        method2();
    }

    public static void method2() throws IOException {
        FileReader file = new FileReader("data.txt");
        file.close();
    }
}