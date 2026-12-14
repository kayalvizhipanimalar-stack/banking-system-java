import java.util.Scanner;

public class BankingSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static String name;
    private static double balance = 0;

    public static void main(String[] args) {
        System.out.println("===== Welcome to Banking System =====");
        System.out.print("Enter account holder name: ");
        name = sc.nextLine();

        int choice;
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = (int) readNumber();

            switch (choice) {
                case 1:
                    deposit();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    System.out.println("Account holder: " + name);
                    System.out.println("Balance: Rs. " + balance);
                    break;
                case 4:
                    System.out.println("Thank you, " + name + "!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1 to 4.");
            }
        } while (choice != 4);
    }

    // Keeps asking until the user types a number
    private static double readNumber() {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a number: ");
            sc.next();
        }
        return sc.nextDouble();
    }

    private static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = readNumber();
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful. Balance: Rs. " + balance);
    }

    private static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = readNumber();
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. Balance: Rs. " + balance);
        }
    }
}