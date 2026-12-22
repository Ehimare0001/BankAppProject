public class Account {

    private String name;
    private int balance;
    private String pin;
    private int number;

    public Account(String name, String pin, int number) {
        this.name = name;
        this.pin = pin;
        this.number = number;
        balance = 0;
    }

    public void deposit(int amount) {

        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }

        balance = balance + amount;
    }

    public void withdraw(int amount, String enteredPin) {

        checkBalance(enteredPin);

        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Withdrawal cannot be completed because the account balance is insufficient");
        }

        balance = balance - amount;
    }

    public int checkBalance(String enteredPin) {

        if (!pin.equals(enteredPin)) {
            throw new InvalidPinException("The PIN entered is incorrect. Please enter the correct PIN");
        }

        return balance;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }
}
