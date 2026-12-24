package workshop_4;

import java.io.FileReader;
import java.io.IOException;

public class task_13 {
    public static void main(String[] args) {

        try (FileReader file = new FileReader("data.txt")) {

            int data;

            while ((data = file.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}