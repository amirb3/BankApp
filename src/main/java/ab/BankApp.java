package ab;

import java.util.Scanner;

/**
 * Main BankApp class - implement the console interface
 * Learning concepts: Scanner input, loops, conditionals, method calls
 */
public class BankApp {
    
    private Scanner scanner;
        
    private Account currentAccount;
    
    public BankApp() {
        scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {        
        BankApp app = new BankApp();
        app.start();
    }
    
    public void start() {
        System.out.println("==============================");
        System.out.println(" Welcome to BankApp 1.0!");
        System.out.println("==============================");
        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    createAccount();
                    break;
                case "2":
                    viewAccountInfo();
                    break;
                case "3":
                    depositMoney();
                    break;
                case "4":
                    withdrawMoney();
                    break;
                case "5":
                    System.out.println("Thank you for using BankApp. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
        scanner.close();
    }    
    
    private void displayMainMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("1. Create Account");
        System.out.println("2. View Account Info");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");            
    }
    
    
    private void createAccount() {
        
        String name = getStringInput("Enter account holder name: ");
        String type = getStringInput("Enter account type: ");
        double balance = getDoubleInput("Enter initial balance: ");
        
        currentAccount = new Account(name, type, balance);
        
        System.out.println("Account Creation Successful");
    }
        
    private void viewAccountInfo() {
        if(currentAccount != null) {
            currentAccount.displayAccountInfo();
        } else {
            System.out.println("Account not found. Please create an account.");
        }
    }
    
    private void depositMoney() {
        
        if(currentAccount != null) {

            Double amount = getDoubleInput("How much do you want to deposit? ");            
            scanner.nextLine();
            boolean success = currentAccount.deposit(amount);

            if (success) {
                System.out.printf("New Balance %.2f\n", currentAccount.getBalance());
            } else {
                System.out.println("Account not found. Please create an account.");
            }
            
        }
    }
        
    private void withdrawMoney() {
        
        Double amount = getDoubleInput("How much do you want to withdraw? ");        
        scanner.nextLine();
        boolean success = currentAccount.withdraw(amount);

        if (success) {
                System.out.printf("New Balance %.2f\n", currentAccount.getBalance());
        } else {
            System.out.println("Account not found. Please create an account.");
        }
    }
    
    
    private double getDoubleInput(String prompt) {
        double value = 0.0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                scanner.nextLine();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        }
        return value;
    }
        
    private String getStringInput(String prompt) {
        String input = "";
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter valid text.");
            }
        }
        return input;
    }
}
