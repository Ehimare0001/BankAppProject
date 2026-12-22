import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public Account registerCustomer(String name, String pin, String openingBalance) {

        int number = accounts.size() + 1;

        Account account = new Account(name, pin, number);

        int amount = Integer.parseInt(openingBalance);

        if (amount < 0) {
            throw new InvalidAmountException(
                    "Opening balance cannot be negative.");
        }

        if (amount > 0) {
            account.deposit(amount);
        }

        accounts.add(account);

        return account;
    }

    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    private Account findAccountOrThrow(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            throw new IllegalArgumentException(
                    "No account is registered with this account number.");
        }

        return account;
    }

    public void deposit(int accountNumber, int amount) {

        Account account = findAccountOrThrow(accountNumber);

        account.deposit(amount);
    }

    public void withdraw(int accountNumber, int amount, String pin) {

        Account account = findAccountOrThrow(accountNumber);

        account.withdraw(amount, pin);
    }

    public void transfer(int sender, int receiver, int amount, String pin) {

        Account senderAccount = findAccountOrThrow(sender);
        Account receiverAccount = findAccountOrThrow(receiver);

        senderAccount.withdraw(amount, pin);

        receiverAccount.deposit(amount);
    }

    public int checkBalance(int accountNumber, String pin) {

        Account account = findAccountOrThrow(accountNumber);

        return account.checkBalance(pin);
    }

    public void removeAccount(int accountNumber, String pin) {

        Account account = findAccountOrThrow(accountNumber);

        account.checkBalance(pin);

        accounts.remove(account);
    }
}
