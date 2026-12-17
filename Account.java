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

    public void deposit(int amount) throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException("Invalid deposit amount");
        }

        balance = balance + amount;
    }

    public void withdraw(int amount, String enteredPin)
            throws InsufficientFundsException, InvalidPinException {

        if (!pin.equals(enteredPin)) {
            throw new InvalidPinException("Incorrect PIN");
        }

        if (amount <= 0) {
            throw new InsufficientFundsException("Invalid withdrawal amount");
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        balance = balance - amount;
    }

    public int checkBalance(String enteredPin) throws InvalidPinException {

        if (!pin.equals(enteredPin)) {
            throw new InvalidPinException("Incorrect PIN");
        }

        return balance;
    }

    int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }
}
