package ab;

import org.junit.Test;
import static org.junit.Assert.*;

public class AccountTest {
    @Test
    public void testAccountCreation() {
        Account acc = new Account("John Doe", "Checking", 100.0);
        assertEquals("John Doe", acc.getAccountHolderName());
        assertEquals("Checking", acc.getAccountType());
        assertEquals(100.0, acc.getBalance(), 0.001);
        assertNotNull(acc.getAccountNumber());
    }

    @Test
    public void testDeposit() {
        Account acc = new Account("Jane Doe", "Savings", 50.0);
        assertTrue(acc.deposit(25.0));
        assertEquals(75.0, acc.getBalance(), 0.001);
        assertFalse(acc.deposit(-10.0));
    }

    @Test
    public void testWithdraw() {
        Account acc = new Account("Sam Smith", "Checking", 200.0);
        assertTrue(acc.withdraw(50.0));
        assertEquals(150.0, acc.getBalance(), 0.001);
        assertFalse(acc.withdraw(300.0)); // Insufficient funds
        assertFalse(acc.withdraw(-20.0)); // Negative amount
    }

    @Test
    public void testToStringAndDisplay() {
        Account acc = new Account("Alex Brown", "Savings", 500.0);
        String info = acc.toString();
        assertTrue(info.contains("Alex Brown"));
        assertTrue(info.contains("Savings"));
        assertTrue(info.contains("500.0"));
    }
}
