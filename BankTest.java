import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void newBank_hasNoAccountTest() {

        Bank accessBank = new Bank("Access Bank");

        assertEquals(0, accessBank.getNumberOfAccounts());
    }

    @Test
    public void createdAccount_AccountCountIsOneTest()
            throws InvalidAmountException, InvalidPinException {

        Bank accessBank = new Bank("Access Bank");

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        int balance = accessBank.checkBalance(account.getNumber(), "1234");

        assertEquals(1, accessBank.getNumberOfAccounts());

        assertEquals(0, balance);
    }

    @Test
    public void createdAccount_deposit7k_balanceIs7kTest()
            throws InvalidAmountException, InvalidPinException {

        Bank accessBank = new Bank("Access Bank");

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        accessBank.deposit(account.getNumber(), 7000);

        int balance = accessBank.checkBalance(account.getNumber(), "1234");

        assertEquals(7000, balance);
    }

    @Test
    public void createdAccount_deposit7k_withdraw3k_balanceIs4kTest()
            throws InvalidAmountException, InsufficientFundsException, InvalidPinException {

        Bank accessBank = new Bank("Access Bank");

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        accessBank.deposit(account.getNumber(), 7000);

        accessBank.withdraw(account.getNumber(), 3000, "1234");

        int balance = accessBank.checkBalance(account.getNumber(), "1234");

        assertEquals(4000, balance);
    }

    @Test
    public void createAccount_deposited_transfer1kToAnotherAccount_balanceIs6kTest()
            throws InvalidAmountException, InsufficientFundsException, InvalidPinException {

        Bank accessBank = new Bank("Access Bank");

        Account sender = accessBank.registerCustomer("Ehis", "1234", "0");

        Account receiver = accessBank.registerCustomer("Gbenga", "5678", "0");

        accessBank.deposit(sender.getNumber(), 7000);

        accessBank.transfer(sender.getNumber(), receiver.getNumber(), 1000, "1234");

        int senderBalance = accessBank.checkBalance(sender.getNumber(), "1234");

        int receiverBalance = accessBank.checkBalance(receiver.getNumber(), "5678");

        assertEquals(6000, senderBalance);

        assertEquals(1000, receiverBalance);
    }

    @Test
    public void createdAccount_checkBalanceWithIncorrectPin_throwsInvalidPinExceptionTest()
            throws InvalidAmountException {

        Bank accessBank = new Bank("Access Bank");

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        accessBank.deposit(account.getNumber(), 7000);

        assertThrows(InvalidPinException.class, () -> {
            accessBank.checkBalance(account.getNumber(), "5678");
        });
    }
}
