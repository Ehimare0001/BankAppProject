import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void testThatNewAccountHasZeroBalance() {

        Account account = new Account("Ehis", "1234", 1);

        assertEquals(0, account.checkBalance("1234"));
    }

    @Test
    public void tesThatDepositMoneyMakesAccountBalanceToIncrease() {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(7000);

        assertEquals(7000, account.checkBalance("1234"));
    }

    @Test
    public void testThatDepositInvalidAmountThrowsInvalidAmountException() {

        Account account = new Account("Ehis", "1234", 1);

        assertThrows(InvalidAmountException.class,
                () -> account.deposit(0));
    }

    @Test
    public void testThatWithdrawMoneyMakesAccountBalanceToDecrease() {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(7000);

        account.withdraw(3000, "1234");

        assertEquals(4000, account.checkBalance("1234"));
    }

    @Test
    public void testThatWithdrawMoreThanTheBalanceThrowsInsufficientFundsException() {

        Account account = new Account("Ehis", "1234", 1);

        account.deposit(7000);

        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(8000, "1234"));
    }

    @Test
    public void testThatIncorrectPinThrowsInvalidPinException() {

        Account account = new Account("Ehis", "1234", 1);

        assertThrows(InvalidPinException.class,
                () -> account.checkBalance("9999"));
    }
}
