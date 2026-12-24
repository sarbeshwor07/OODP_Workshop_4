package workshop_4;

import java.util.Scanner;

public class task_9 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        try {
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative.");
            }

            System.out.println("Your age is: " + age);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: " + e.getMessage());
        }

        input.close();
    }
}