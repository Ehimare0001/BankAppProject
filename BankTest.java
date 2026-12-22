import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void testThatNewBankHasNoRegisteredAccounts() {

        Bank accessBank = new Bank();

        assertNull(accessBank.findAccount(1));
    }

    @Test
    public void testThatRegisteredCustomerAccountIsCreated() {

        Bank accessBank = new Bank();

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        assertNotNull(account);
        assertEquals(1, account.getNumber());
    }

    @Test
    public void testThatDepositMoneyMakesAccountBalanceToIncrease() {

        Bank accessBank = new Bank();

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        accessBank.deposit(account.getNumber(), 7000);

        assertEquals(7000, accessBank.checkBalance(account.getNumber(), "1234"));
    }

    @Test
    public void testThatWithdrawMoneyMakesAccountBalanceToDecrease() {

        Bank accessBank = new Bank();

        Account account = accessBank.registerCustomer("Ehis", "1234", "0");

        accessBank.deposit(account.getNumber(), 7000);

        accessBank.withdraw(account.getNumber(), 3000, "1234");

        assertEquals(4000, accessBank.checkBalance(account.getNumber(), "1234"));
    }

    @Test
    public void testThatTransferMoneyMakeSenderAndReceiverBalancesToBeUpdated() {

        Bank accessBank = new Bank();

        Account ehisAccount = accessBank.registerCustomer("Ehis", "1234", "0");

        Account gbengaAccount = accessBank.registerCustomer("Gbenga", "5678", "0");

        accessBank.deposit(ehisAccount.getNumber(), 7000);

        accessBank.transfer(
                ehisAccount.getNumber(),
                gbengaAccount.getNumber(),
                1000,
                "1234"
        );

        assertEquals(6000, accessBank.checkBalance(ehisAccount.getNumber(), "1234"));

        assertEquals(1000, accessBank.checkBalance(gbengaAccount.getNumber(), "5678"));
    }

    @Test
    public void testThatInvalidAccountNumberWillThrowsException() {

        Bank accessBank = new Bank();

        assertThrows(IllegalArgumentException.class,
                () -> accessBank.checkBalance(999, "1234"));
    }
}
