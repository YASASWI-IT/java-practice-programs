import java.util.Scanner; // Import statement

/** 
 * A real-time Bank Account Manager program 
 * Demonstrates OOP, data types, operators, and control statements
 */
public class BankAccount {
    // Symbolic constant
    static final double MIN_BALANCE = 100.0;

    // Instance variables (data members)
    private String accountHolder; // String data type
    private int accountNumber;    // int data type
    private double balance;       // double data type

    // Constructor: initializes account details
    public BankAccount(String accHolder, int accNum, double initialDeposit) {
        accountHolder = accHolder;            // Assignment operator
        accountNumber = accNum;
        balance = initialDeposit;             // Use of assignment
    }

    // Deposit money
    public void deposit(double amount) {
        balance += amount;                    // Arithmetic operator
        System.out.println("Deposited: $" + amount);
    }

    // Withdraw money with condition checks
    public boolean withdraw(double amount) {
        if (amount <= balance && (balance - amount) >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            return true;
        } else if (amount > balance) {
            System.out.println("Insufficient funds!"); // Using if-else
        } else {
            System.out.println("Cannot go below minimum balance."); // Nested if
        }
        return false;
    }

    // Display account details
    public void display() {
        System.out.println("\n=== Account Summary ===");
        System.out.println("Account Holder:\t" + accountHolder + "\nAccount Number:\t" + accountNumber);
        System.out.println("Balance:\t$" + balance); // Escape sequence in output
    }

    // Main method: program entry point
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Command-line arguments (tokens, variable identification, type casting)
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Account Number: ");
        int accNum = scanner.nextInt();
        System.out.print("Enter Initial Deposit: ");
        double initDeposit = scanner.nextDouble();

        // Object creation
        BankAccount myAccount = new BankAccount(name, accNum, initDeposit);

        // Menu-driven loop using switch, for, while, and do-while
        boolean running = true;  // Boolean data type
        while (running) {
            System.out.println("\nChoose Operation:");
            System.out.println("1. Deposit\n2. Withdraw\n3. Display\n4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) { // Switch statement
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmt = scanner.nextDouble();
                    myAccount.deposit(depositAmt);
                    break;      // Break statement
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmt = scanner.nextDouble();
                    myAccount.withdraw(withdrawAmt); // method call
                    break;
                case 3:
                    myAccount.display();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using Bank Account Manager.");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        // Example of ternary operator, increment, decrement, for loop, for-each, continue
        int[] lastFiveTransactions = {200, -100, 50, -50, 100}; // Array: elements/tokens/literals
        System.out.println("\nTransaction History (last five):");
        for (int i = 0; i < lastFiveTransactions.length; ++i) { // For loop, increment
            if (lastFiveTransactions[i] == 0)
                continue; // Continue statement
            String type = (lastFiveTransactions[i] > 0) ? "Deposit" : "Withdraw"; // Ternary operator
            System.out.println((i+1) + ". " + type + ": $" + Math.abs(lastFiveTransactions[i]));
        }

        // for-each, bitwise operator, do-while
        int sum = 0; int count = 0;
        do {
            for (int amount : lastFiveTransactions) { // For-each loop
                if ((amount & 1) == 1) // Bitwise AND - check if amount is odd
                    sum += amount;
                ++count;
                if (count >= lastFiveTransactions.length) break;
            }
        } while (count < lastFiveTransactions.length);

        System.out.println("\nSum of odd transactions: $" + sum); // Demonstrating result
        scanner.close(); // Closing scanner (good style)
    }
}