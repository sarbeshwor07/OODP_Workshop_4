package workshop_4;

import java.util.Scanner;

public class task_19 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            System.out.println("You entered: " + number);

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter an integer.");
        }

        input.close();

        System.out.println("Program continues...");
    }
}