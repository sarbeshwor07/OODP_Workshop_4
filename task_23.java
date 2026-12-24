package workshop_4;

import java.util.Scanner;

// Custom Exception 1: for invalid salary
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// Custom Exception 2: for invalid department
class InvalidDepartmentException extends Exception {
    public InvalidDepartmentException(String message) {
        super(message);
    }
}

// Custom Exception 3: for invalid employee ID
class InvalidEmployeeIdException extends Exception {
    public InvalidEmployeeIdException(String message) {
        super(message);
    }
}

public class task_23 {

    static void validateEmployee(int id, String department, double salary)
            throws InvalidEmployeeIdException, InvalidDepartmentException, InvalidSalaryException {

        if (id <= 0) {
            throw new InvalidEmployeeIdException("Employee ID must be a positive number. Got: " + id);
        }

        if (department == null || department.trim().isEmpty()) {
            throw new InvalidDepartmentException("Department name cannot be empty.");
        }

        if (salary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative. Got: " + salary);
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = input.nextInt();

        input.nextLine(); // consume newline

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter Salary: ");
        double salary = input.nextDouble();

        try {
            validateEmployee(id, department, salary);
            System.out.println("\nEmployee details are valid.");
            System.out.println("ID: " + id + " | Department: " + department + " | Salary: " + salary);

        } catch (InvalidEmployeeIdException e) {
            System.out.println("Employee ID Error: " + e.getMessage());

        } catch (InvalidDepartmentException e) {
            System.out.println("Department Error: " + e.getMessage());

        } catch (InvalidSalaryException e) {
            System.out.println("Salary Error: " + e.getMessage());
        }

        input.close();
    }
}