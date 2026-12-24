package workshop_4;

import java.io.FileReader;
import java.io.IOException;

public class task_10 {
    public static void main(String[] args) {

        try {
            readFile();

        } catch (IOException e) {
            System.out.println("Exception handled: File not found.");
        }
    }

    public static void readFile() throws IOException {
        FileReader file = new FileReader("data.txt");
        System.out.println("File opened successfully.");
        file.close();
    }
}