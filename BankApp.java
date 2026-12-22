import java.util.Scanner;

public class BankApp {

    private static Scanner input = new Scanner(System.in);

    private static Bank accessBank = new Bank();

    public static void main(String[] args) {

        while (true) {

            System.out.println("Welcome to Access Bank ATM");

            System.out.println("1. Register");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            char userChoice = input.next().charAt(0);

            try {

                switch (userChoice) {

                    case '1' -> register();

                    case '2' -> checkBalance();

                    case '3' -> deposit();

                    case '4' -> withdraw();

                    case '5' -> transfer();

                    case '6' -> {
                        System.out.println("Thank you for banking with Access Bank.");
                        return;
                    }

                    default -> System.out.println("Invalid choice.");
                }

            } catch (RuntimeException exception) {

                System.out.println(exception.getMessage());
            }
        }
    }

    private static void register() {

        System.out.print("Enter your name: ");
        String name = input.next();

        System.out.print("Create your PIN: ");
        String pin = input.next();

        System.out.print("Enter opening balance: ");
        String openingBalance = input.next();

        Account account = accessBank.registerCustomer(name, pin, openingBalance);

        System.out.println("Registration successful.");

        System.out.println("Your account number is: " + account.getNumber());
    }

    private static void checkBalance() {

        System.out.print("Enter your account number: ");
        int accountNumber = input.nextInt();

        System.out.print("Enter your PIN: ");
        String pin = input.next();

        int balance = accessBank.checkBalance(accountNumber, pin);

        System.out.println("Your balance is: " + balance);
    }

    private static void deposit() {

        System.out.print("Enter your account number: ");
        int accountNumber = input.nextInt();

        System.out.print("Enter amount to deposit: ");
        int amount = input.nextInt();

        accessBank.deposit(accountNumber, amount);

        System.out.println("Deposit successful.");
    }

    private static void withdraw() {

        System.out.print("Enter your account number: ");
        int accountNumber = input.nextInt();

        System.out.print("Enter amount to withdraw: ");
        int amount = input.nextInt();

        System.out.print("Enter your PIN: ");
        String pin = input.next();

        accessBank.withdraw(accountNumber, amount, pin);

        System.out.println("Withdrawal successful.");
    }

    private static void transfer() {

        System.out.print("Enter your account number: ");
        int sender = input.nextInt();

        System.out.print("Enter receiver's account number: ");
        int receiver = input.nextInt();

        System.out.print("Enter amount to transfer: ");
        int amount = input.nextInt();

        System.out.print("Enter your PIN: ");
        String pin = input.next();

        accessBank.transfer(sender, receiver, amount, pin);

        System.out.println("Transfer successful.");
    }
}
