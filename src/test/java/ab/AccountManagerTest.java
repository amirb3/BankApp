package ab;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

/**
 * JUnit Test class for AccountManager
 * This class provides comprehensive JUnit testing for all AccountManager methods
 * Run this in VS Code using the Test Runner
 */
public class AccountManagerTest {
    private AccountManager accountManager;
    
    @Before
    public void setUp() {
        accountManager = new AccountManager();
    }
    
    @Test
    public void testCreateAccountValid() {
        // Test creating a valid account with initial balance
        Account account1 = accountManager.createAccount("John Doe", "Checking", 1000.0);
        assertNotNull("Account should be created successfully", account1);
        assertEquals("John Doe", account1.getAccountHolderName());
        assertEquals("Checking", account1.getAccountType());
        assertEquals(1000.0, account1.getBalance(), 0.001);
        
        // Test creating a valid account without initial balance
        Account account2 = accountManager.createAccount("Jane Smith", "Savings");
        assertNotNull("Account should be created successfully", account2);
        assertEquals("Jane Smith", account2.getAccountHolderName());
        assertEquals("Savings", account2.getAccountType());
        assertEquals(0.0, account2.getBalance(), 0.001);
    }
    
    @Test
    public void testCreateAccountInvalid() {
        // Test creating account with negative balance
        Account account1 = accountManager.createAccount("Bob Johnson", "Checking", -100.0);
        assertNull("Account with negative balance should not be created", account1);
        
        // Test creating account with null name
        Account account2 = accountManager.createAccount(null, "Checking", 500.0);
        assertNull("Account with null name should not be created", account2);
        
        // Test creating account with empty name
        Account account3 = accountManager.createAccount("", "Checking", 500.0);
        assertNull("Account with empty name should not be created", account3);
        
        // Test creating account with null account type
        Account account4 = accountManager.createAccount("Alex Brown", null, 500.0);
        assertNull("Account with null account type should not be created", account4);
    }
    
    @Test
    public void testAddAccount() {
        // Create an account externally
        Account externalAccount = new Account("External User", "Business", 5000.0);
        
        // Test adding a valid account
        assertTrue("Valid account should be added successfully", 
                  accountManager.addAccount(externalAccount));
        
        // Test adding null account
        assertFalse("Null account should not be added", 
                   accountManager.addAccount(null));
    }
    
    @Test
    public void testFindAccountByNumber() {
        // Create test account
        Account account = accountManager.createAccount("Alice Brown", "Checking", 1500.0);
        String accountNumber = account.getAccountNumber();
        
        // Test finding existing account
        Account foundAccount = accountManager.findAccountByNumber(accountNumber);
        assertNotNull("Existing account should be found", foundAccount);
        assertEquals(account, foundAccount);
        
        // Test finding non-existing account
        Account notFoundAccount = accountManager.findAccountByNumber("999999999");
        assertNull("Non-existing account should not be found", notFoundAccount);
        
        // Test finding with null account number
        Account nullNumberAccount = accountManager.findAccountByNumber(null);
        assertNull("Null account number should return null", nullNumberAccount);
    }
    
    @Test
    public void testFindAccountsByName() {
        // Create multiple test accounts with same name
        Account account1 = accountManager.createAccount("Charlie Davis", "Checking", 1000.0);
        Account account2 = accountManager.createAccount("Charlie Davis", "Savings", 2000.0);
        Account account3 = accountManager.createAccount("Diana Evans", "Checking", 1500.0);
        
        // Test finding multiple accounts by name
        List<Account> charlieAccounts = accountManager.findAccountsByName("Charlie Davis");
        assertEquals("Should find 2 accounts for Charlie Davis", 2, charlieAccounts.size());
        assertTrue("Should contain first account", charlieAccounts.contains(account1));
        assertTrue("Should contain second account", charlieAccounts.contains(account2));
        
        // Test finding single account by name
        List<Account> dianaAccounts = accountManager.findAccountsByName("Diana Evans");
        assertEquals("Should find 1 account for Diana Evans", 1, dianaAccounts.size());
        assertTrue("Should contain Diana's account", dianaAccounts.contains(account3));
        
        // Test finding non-existing name
        List<Account> nonExistingAccounts = accountManager.findAccountsByName("Nobody Here");
        assertTrue("Non-existing name should return empty list", nonExistingAccounts.isEmpty());
        
        // Test finding with null name
        List<Account> nullNameAccounts = accountManager.findAccountsByName(null);
        assertTrue("Null name should return empty list", nullNameAccounts.isEmpty());
    }
    
    @Test
    public void testRemoveAccount() {
        // Create test account
        Account account = accountManager.createAccount("Frank Green", "Checking", 1000.0);
        String accountNumber = account.getAccountNumber();
        
        // Test removing existing account
        assertTrue("Existing account should be removed successfully", 
                  accountManager.removeAccount(accountNumber));
        
        // Verify account was removed
        Account shouldBeNull = accountManager.findAccountByNumber(accountNumber);
        assertNull("Account should no longer exist after removal", shouldBeNull);
        
        // Test removing non-existing account
        assertFalse("Non-existing account removal should return false", 
                   accountManager.removeAccount("999999999"));
    }
    
    @Test
    public void testGetAllAccounts() {
        // Create test accounts
        Account account1 = accountManager.createAccount("Grace Harris", "Checking", 1000.0);
        Account account2 = accountManager.createAccount("Henry Jones", "Savings", 2000.0);
        
        // Test getting all accounts
        List<Account> allAccounts = accountManager.getAllAccounts();
        assertEquals("Should return 2 accounts", 2, allAccounts.size());
        assertTrue("Should contain first account", allAccounts.contains(account1));
        assertTrue("Should contain second account", allAccounts.contains(account2));
        
        // Test that returned list is a defensive copy
        allAccounts.clear(); // Clear the returned list
        List<Account> accountsAgain = accountManager.getAllAccounts();
        assertEquals("Original list should still have 2 accounts (defensive copy)", 
                    2, accountsAgain.size());
    }
    
    @Test
    public void testGetAccountCount() {
        // Test empty account manager
        assertEquals("Empty account manager should have 0 accounts", 
                    0, accountManager.getAccountCount());
        
        // Add some accounts
        accountManager.createAccount("Iris King", "Checking", 1000.0);
        accountManager.createAccount("Jack Lopez", "Savings", 2000.0);
        
        // Test count after adding accounts
        assertEquals("Should have 2 accounts after adding", 
                    2, accountManager.getAccountCount());
        
        // Remove an account
        List<Account> accounts = accountManager.findAccountsByName("Iris King");
        accountManager.removeAccount(accounts.get(0).getAccountNumber());
        
        // Test count after removing account
        assertEquals("Should have 1 account after removing", 
                    1, accountManager.getAccountCount());
    }
    
    @Test
    public void testGetTotalBalance() {
        // Test empty account manager
        assertEquals("Empty account manager should have $0 balance", 
                    0.0, accountManager.getTotalBalance(), 0.001);
        
        // Add some accounts
        accountManager.createAccount("Kate Moore", "Checking", 1000.0);
        accountManager.createAccount("Liam Nelson", "Savings", 2000.0);
        
        // Test total balance
        assertEquals("Total balance should be $3000", 
                    3000.0, accountManager.getTotalBalance(), 0.001);
        
        // Add another account
        accountManager.createAccount("Mia Olsen", "Business", 5000.0);
        
        // Test updated total balance
        assertEquals("Updated total balance should be $8000", 
                    8000.0, accountManager.getTotalBalance(), 0.001);
    }
    
    @Test
    public void testGetAccountsByType() {
        // Add accounts of different types
        Account checking1 = accountManager.createAccount("Noah Parker", "Checking", 1000.0);
        Account savings1 = accountManager.createAccount("Olivia Quinn", "Savings", 2000.0);
        Account checking2 = accountManager.createAccount("Peter Roberts", "Checking", 1500.0);
        Account business1 = accountManager.createAccount("Quinn Smith", "Business", 5000.0);
        
        // Test getting accounts by type
        List<Account> checkingAccounts = accountManager.getAccountsByType("Checking");
        assertEquals("Should have 2 Checking accounts", 2, checkingAccounts.size());
        assertTrue("Should contain first checking account", checkingAccounts.contains(checking1));
        assertTrue("Should contain second checking account", checkingAccounts.contains(checking2));
        
        List<Account> savingsAccounts = accountManager.getAccountsByType("Savings");
        assertEquals("Should have 1 Savings account", 1, savingsAccounts.size());
        assertTrue("Should contain savings account", savingsAccounts.contains(savings1));
        
        List<Account> businessAccounts = accountManager.getAccountsByType("Business");
        assertEquals("Should have 1 Business account", 1, businessAccounts.size());
        assertTrue("Should contain business account", businessAccounts.contains(business1));
        
        List<Account> nonExistingType = accountManager.getAccountsByType("Investment");
        assertTrue("Non-existing account type should return empty list", nonExistingType.isEmpty());
        
        List<Account> nullType = accountManager.getAccountsByType(null);
        assertTrue("Null account type should return empty list", nullType.isEmpty());
    }
    
    @Test
    public void testTransferMoney() {
        // Create source and destination accounts
        Account sourceAccount = accountManager.createAccount("Adam Brown", "Checking", 1000.0);
        Account destAccount = accountManager.createAccount("Barbara Clark", "Savings", 500.0);
        
        String sourceAccountNumber = sourceAccount.getAccountNumber();
        String destAccountNumber = destAccount.getAccountNumber();
        
        // Test valid transfer
        assertTrue("Valid transfer should succeed", 
                  accountManager.transferMoney(sourceAccountNumber, destAccountNumber, 300.0));
        
        // Verify balances after transfer
        assertEquals("Source account balance should be $700", 
                    700.0, sourceAccount.getBalance(), 0.001);
        assertEquals("Destination account balance should be $800", 
                    800.0, destAccount.getBalance(), 0.001);
        
        // Test transfer with insufficient funds
        assertFalse("Transfer with insufficient funds should fail", 
                   accountManager.transferMoney(sourceAccountNumber, destAccountNumber, 1000.0));
        
        // Test transfer with negative amount
        assertFalse("Transfer with negative amount should fail", 
                   accountManager.transferMoney(sourceAccountNumber, destAccountNumber, -100.0));
        
        // Test transfer with non-existing source account
        assertFalse("Transfer with non-existing source account should fail", 
                   accountManager.transferMoney("999999999", destAccountNumber, 100.0));
        
        // Test transfer with non-existing destination account
        assertFalse("Transfer with non-existing destination account should fail", 
                   accountManager.transferMoney(sourceAccountNumber, "999999999", 100.0));
    }
    
    @Test
    public void testAccountExists() {
        // Create test account
        Account account = accountManager.createAccount("Charles Davis", "Checking", 1000.0);
        String accountNumber = account.getAccountNumber();
        
        // Test existing account
        assertTrue("Existing account should exist", 
                  accountManager.accountExists(accountNumber));
        
        // Test non-existing account
        assertFalse("Non-existing account should not exist", 
                   accountManager.accountExists("999999999"));
    }
    
    @Test
    public void testGetAccountsWithMinBalance() {
        // Create accounts with different balances
        Account account1 = accountManager.createAccount("David Evans", "Checking", 100.0);
        Account account2 = accountManager.createAccount("Emily Fox", "Savings", 500.0);
        Account account3 = accountManager.createAccount("Frank Green", "Business", 1000.0);
        Account account4 = accountManager.createAccount("Grace Harris", "Checking", 1500.0);
        
        // Test getting accounts with minimum balance
        List<Account> accounts500 = accountManager.getAccountsWithMinBalance(500.0);
        assertEquals("Should have 3 accounts with min balance $500", 3, accounts500.size());
        assertFalse("Should not contain $100 account", accounts500.contains(account1));
        assertTrue("Should contain $500 account", accounts500.contains(account2));
        assertTrue("Should contain $1000 account", accounts500.contains(account3));
        assertTrue("Should contain $1500 account", accounts500.contains(account4));
        
        List<Account> accounts1000 = accountManager.getAccountsWithMinBalance(1000.0);
        assertEquals("Should have 2 accounts with min balance $1000", 2, accounts1000.size());
        assertTrue("Should contain $1000 account", accounts1000.contains(account3));
        assertTrue("Should contain $1500 account", accounts1000.contains(account4));
        
        List<Account> accounts2000 = accountManager.getAccountsWithMinBalance(2000.0);
        assertTrue("Should have 0 accounts with min balance $2000", accounts2000.isEmpty());
    }
    
    @Test
    public void testUpdateAccountHolderName() {
        // Create test account
        Account account = accountManager.createAccount("Henry Jones", "Checking", 1000.0);
        String accountNumber = account.getAccountNumber();
        
        // Test valid update
        assertTrue("Valid name update should succeed", 
                  accountManager.updateAccountHolderName(accountNumber, "Henry Smith"));
        
        // Verify name was updated
        assertEquals("Name should be updated", "Henry Smith", account.getAccountHolderName());
        
        // Test update with empty name
        assertFalse("Update with empty name should fail", 
                   accountManager.updateAccountHolderName(accountNumber, ""));
        
        // Test update with null name
        assertFalse("Update with null name should fail", 
                   accountManager.updateAccountHolderName(accountNumber, null));
        
        // Test update with non-existing account
        assertFalse("Update non-existing account should fail", 
                   accountManager.updateAccountHolderName("999999999", "Test Name"));
    }
}
