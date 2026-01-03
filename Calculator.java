import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        System.out.println("===== SIMPLE CALCULATOR =====");

        while (!exit) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            double num1, num2, result;

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    saveToFile(num1 + " + " + num2 + " = " + result);
                }
                case 2 -> {
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    saveToFile(num1 + " - " + num2 + " = " + result);
                }
                case 3 -> {
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    saveToFile(num1 + " * " + num2 + " = " + result);
                }
                case 4 -> {
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    if (num2 == 0) {
                        System.out.println("Cannot divide by zero!");
                    } else {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                        saveToFile(num1 + " / " + num2 + " = " + result);
                    }
                }
                case 5 -> {
                    exit = true;
                    System.out.println("Exiting Calculator...");
                }
                default -> System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    // Method to save calculations in a file
    static void saveToFile(String data) {
        try (FileWriter fw = new FileWriter("calculation_history.txt", true)) {
            fw.write(data + "\n");
        } catch (IOException e) {
            System.out.println("Error saving calculation.");
        }
    }
}
