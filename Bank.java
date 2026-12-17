import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String name;
    private List<Account> accounts;

    public Bank(String name) {
        this.name = name;
        accounts = new ArrayList<>();
    }

    public void deposit(int accountNumber, int amount)
            throws InvalidAmountException {

        Account account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount);
        }
    }

    public void withdraw(int accountNumber, int amount, String pin)
            throws InsufficientFundsException, InvalidPinException {

        Account account = findAccount(accountNumber);

        if (account != null) {
            account.withdraw(amount, pin);
        }
    }

    public void transfer(int sender, int receiver, int amount, String pin)
            throws InsufficientFundsException, InvalidPinException,
            InvalidAmountException {

        Account senderAccount = findAccount(sender);
        Account receiverAccount = findAccount(receiver);

        if (senderAccount != null && receiverAccount != null) {

            senderAccount.withdraw(amount, pin);

            receiverAccount.deposit(amount);
        }
    }

    public int checkBalance(int accountNumber, String pin)
            throws InvalidPinException {

        Account account = findAccount(accountNumber);

        if (account != null) {
            return account.checkBalance(pin);
        }

        return -1;
    }

    public Account registerCustomer(String customerName, String pin,
                                     String openingDeposit)
            throws InvalidAmountException {

        int accountNumber = 1;

        for (Account account : accounts) {
            if (account.getNumber() >= accountNumber) {
                accountNumber = account.getNumber() + 1;
            }
        }

        Account newAccount = new Account(customerName, pin, accountNumber);

        int amount = Integer.parseInt(openingDeposit);

        if (amount > 0) {
            newAccount.deposit(amount);
        } else if (amount < 0) {
            throw new InvalidAmountException("Invalid opening deposit");
        }

        accounts.add(newAccount);

        return newAccount;
    }

    public void removeAccount(int accountNumber, String pin)
            throws InvalidPinException {

        Account account = findAccount(accountNumber);

        if (account != null) {

            account.checkBalance(pin);

            accounts.remove(account);
        }
    }

    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }
}
