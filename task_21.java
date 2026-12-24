package workshop_4;

import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class task_21{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String filename = input.nextLine();

        try {
            FileReader file = new FileReader(filename);

            int data;

            while ((data = file.read()) != -1) {
                System.out.print((char) data);
            }

            file.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        input.close();
    }
}