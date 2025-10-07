package lab2;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in); 
        int y=30;
        int x=40;
        
        System.out.print("Enter the first number: ");
        // Read the first integer from the user
        int num1 = scanner.nextInt(); 
        
        System.out.print("Enter the second number: ");
        // Read the second integer from the user
        int num2 = scanner.nextInt(); 
        
        // Calculate the sum
        int sum = num1 + num2; 
        
        // Print the result
        System.out.println("The sum is: " + sum);
        
        // Close the scanner object to free up resources
        scanner.close(); 
    }
}