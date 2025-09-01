package ab;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit test for Account class
 */
public class BankAppTest {

    @Test
    public void testAccountCreation() {
        Account acc = new Account("Alice", "Checking", 100.0);
        assertEquals("Alice", acc.getAccountHolderName());
        assertEquals("Checking", acc.getAccountType());
        assertEquals(100.0, acc.getBalance(), 0.001);
        assertNotNull(acc.getAccountNumber());
    }

    @Test
    public void testAccountDeposit() {
        Account acc = new Account("Bob", "Savings", 50.0);
        boolean result = acc.deposit(25.0);
        assertTrue(result);
        assertEquals(75.0, acc.getBalance(), 0.001);
    }

    @Test
    public void testAccountDepositNegative() {
        Account acc = new Account("Bob", "Savings", 50.0);
        boolean result = acc.deposit(-10.0);
        assertFalse(result);
        assertEquals(50.0, acc.getBalance(), 0.001);
    }

    @Test
    public void testAccountWithdraw() {
        Account acc = new Account("Charlie", "Checking", 200.0);
        boolean result = acc.withdraw(50.0);
        assertTrue(result);
        assertEquals(150.0, acc.getBalance(), 0.001);
    }

    @Test
    public void testAccountWithdrawInsufficientFunds() {
        Account acc = new Account("Dana", "Savings", 30.0);
        boolean result = acc.withdraw(40.0);
        assertFalse(result);
        assertEquals(30.0, acc.getBalance(), 0.001);
    }

    @Test
    public void testAccountWithdrawNegative() {
        Account acc = new Account("Eve", "Checking", 100.0);
        boolean result = acc.withdraw(-20.0);
        assertFalse(result);
        assertEquals(100.0, acc.getBalance(), 0.001);
    }
}
