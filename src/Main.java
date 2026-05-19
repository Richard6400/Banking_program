import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0;                                                 // initial balance
        boolean isRunning = true;                                           // boolean variable for the while loop
        int choice;                                                         // integer variable for the options

        while (isRunning) {
            System.out.println("**************************");
            System.out.println("WELCOME TO BANKING PROGRAM");
            System.out.println("**************************");
            System.out.println("1. SHOW BALANCE");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. EXIT");
            System.out.println("**************************");

            System.out.print("Enter your choice (1-4): ");                  // entering the choice
            choice = scanner.nextInt();

            switch (choice) {                                               // examination of the choice
                case 1 -> showBalance(balance);                             // showing balance
                case 2 -> balance = balance + deposit();                    // adding money to the account
                case 3 -> balance = balance - withdraw(balance);            // withdrawing money from the account
                case 4 -> isRunning = false;                                // exiting the while loop
                default -> System.out.println("Invalid choice");
            }
        }
        System.out.println("\n***************************");
        System.out.println("THANK YOU! HAVE A NICE DAY!");
        System.out.println("***************************");

        scanner.close();
    }

    static void showBalance(double balance) {                               // method for showing the balance
        System.out.println("**************************");
        System.out.printf("$%.2f\n", balance);                              // format how the balance is shown
    }

    static double deposit() {                                               // method for deposit

        double amount;

        System.out.println("Enter amount to deposit: ");
        amount = scanner.nextDouble();

        if (amount < 0) {                                                   // checking if the amount is positive
            System.out.println("The amount cannot be negative.\n");
            return 0;

        } else {
            return amount;
        }
    }

    static double withdraw(double balance) {                                // method for withdrawing the money

        double amount;
        System.out.print("Enter amount to withdraw: ");
        amount = scanner.nextDouble();

        if (amount > balance) {                                             // checking if there is enough money to withdraw
            System.out.println("INSUFFICIENT FUNDS\n");
            return 0;

        } else if (amount < 0) {                                            // or if the balance is even positive
            System.out.println("The amount cannot be negative.\n");
            return 0;

        } else {
            return amount;
        }
    }

}