import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void createdAccount_hasZeroBalanceTest() throws InvalidPinException {

        Account account = new Account("Ehis", "1234", 1);

        assertEquals(0, account.checkBalance("1234"));
    }

    @Test
    public void deposit7k_balanceIs7kTest() throws InvalidAmountException, InvalidPinException {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(7000);

        assertEquals(7000, account.checkBalance("1234"));
    }

    @Test
    public void deposit7k_withdraw3k_balanceIs4kTest()
            throws InvalidAmountException, InsufficientFundsException, InvalidPinException {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(7000);

        account.withdraw(3000, "1234");

        assertEquals(4000, account.checkBalance("1234"));
    }

    @Test
    public void withdrawWithIncorrectPin_throwsInvalidPinExceptionTest()
            throws InvalidAmountException {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(7000);

        assertThrows(InvalidPinException.class, () -> {
            account.withdraw(3000, "5678");
        });
    }

    @Test
    public void depositNegativeAmount_throwsInvalidAmountExceptionTest() {

        Account account = new Account("Ehis", "1234", 1);

        assertThrows(InvalidAmountException.class, () -> {
            account.deposit(-500);
        });
    }

    @Test
    public void withdrawMoreThanBalance_throwsInsufficientFundsExceptionTest()
            throws InvalidAmountException {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(4000);

        assertThrows(InsufficientFundsException.class, () -> {
            account.withdraw(6000, "1234");
        });
    }
}
