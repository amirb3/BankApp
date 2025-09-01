package ab;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * AccountManager class - manages multiple bank accounts
 * Learning concepts: Collections, searching, data management, encapsulation 
 */
public class AccountManager {    
    
    private List<Account> accounts;
    
    /**
     * Constructor - initialize the accounts collection 
     */
    public AccountManager() {        
        accounts = new ArrayList<Account>();
    }
    
    /**
     * Add a new account to the manager
     * @param account The account to add
     * @return true if account was added successfully, false otherwise
     */
    public boolean addAccount(Account account) {        
        if (account != null) {
            accounts.add(account);
            return true;
        } else {
            System.out.println("Account was not able to be added.");
            return false;
        }
    }
    
    /**
     * Create a new account and add it to the manager
     * @param accountHolderName Name of the account holder
     * @param accountType Type of account (e.g., "Checking", "Savings")
     * @param initialBalance Initial balance for the account
     * @return The newly created Account object, or null if creation failed
     */
    public Account createAccount(String accountHolderName, String accountType, double initialBalance) {
        
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            System.out.println("Account creation failed: Account Name cannot be empty.");
            return null;
        } else if (accountType == null || accountType.trim().isEmpty()) {
            System.out.println("Account creation failed: Account type cannot be empty.");
            return null;
        } else if (initialBalance < 0) {
            System.out.println("Account creation failed: Initial balance can't negative.");
            return null;
        }

        Account account = new Account(accountHolderName, accountType, initialBalance);
        if (addAccount(account)) {
            return account;
        } else {
            System.out.println("Account creation failed: Could not add account to colleciton.");
            return null;
        }
        
    }
    
    /**
     * Create a new account with zero initial balance
     * @param accountHolderName Name of the account holder
     * @param accountType Type of account
     * @return The newly created Account object, or null if creation failed
     */
    public Account createAccount(String accountHolderName, String accountType) {
        return createAccount(accountHolderName, accountType, 0.0);        
    }
    
    /**
     * Find an account by account number
     * @param accountNumber The account number to search for
     * @return The Account object if found, null otherwise
     */
    public Account findAccountByNumber(String accountNumber) {        
        if (accountNumber == null) {
            return null;
        }

        for (Account account : accounts) {
            if (account != null && accountNumber.equals(account.getAccountNumber())) {
                return account;
            }
        }        
        return null;
    }
    
    /**
     * Find accounts by account holder name
     * @param accountHolderName The name to search for
     * @return List of accounts belonging to this person (empty list if none found)
     */
    public List<Account> findAccountsByName(String accountHolderName) {        

        List<Account> matchingAccounts = new ArrayList<>();

        if (accountHolderName == null) {
            return matchingAccounts;
        }

        for (Account account : accounts) {
            if (account != null && accountHolderName.equals(account.getAccountHolderName())) {
                matchingAccounts.add(account);
            }
        }      
        
        return matchingAccounts;
    }
    
    /**
     * Remove an account by account number
     * @param accountNumber The account number to remove
     * @return true if account was removed, false if not found
     */
    public boolean removeAccount(String accountNumber) {        
        Account account = findAccountByNumber(accountNumber);

        if (account != null) {
            return accounts.remove(account);
        }               
        return false;
    }
    
    /**
     * Get all accounts
     * @return List of all accounts (defensive copy recommended)
     */
    public List<Account> getAllAccounts() { 
        return new ArrayList<>(accounts);
    }
    
    /**
     * Get the total number of accounts
     * @return Number of accounts managed
     */
    public int getAccountCount() {
        return accounts.size();
    }
    
    /**
     * Get total balance across all accounts
     * @return Sum of all account balances
     */
    public double getTotalBalance() {        
        double totalBalance = 0.0;
        for (Account account : accounts) {
            if (account != null) {
            totalBalance += account.getBalance();
            }
        }
        return totalBalance;
    }
    
    /**
     * Get accounts by type
     * @param accountType The account type to filter by
     * @return List of accounts of the specified type
     */
    public List<Account> getAccountsByType(String accountType) {        

        List<Account> matchingTypes = new ArrayList<>();

        if (accountType == null) {
            return matchingTypes;
        }
        
        for (Account account : accounts) {
            if (accountType != null && accountType.equals(account.getAccountType())) {
                matchingTypes.add(account);
            }
        }
    
        return matchingTypes;
    }
    
    /**
     * Display all accounts
     */
    public void displayAllAccounts() {        

        if (accounts == null || accounts.isEmpty()) {
            System.out.println("There are no accounts to dispaly.");
            return;
        } 

        System.out.println("===== ALL ACCOUNTS =====");
        System.out.println("------------------------");

        for (Account account : accounts) {
            if (account != null) {
                account.displayAccountInfo();
                System.out.println("------------------------");
            }
        }

        
    }
    
    /**
     * Display summary information
     */
    public void displaySummary() {       

        System.out.printf("Total number of accounts %d%n", getAccountCount());
        System.out.printf("Total balance across all accounts $%,.2f%n", getTotalBalance());

        System.out.println("\nBreakdown by account type:");
        System.out.println("--------------------------");

        Map<String, Long> accountsByType = accounts.stream()
        .filter(account -> account != null && account.getAccountType() != null)
        .collect(Collectors.groupingBy(Account::getAccountType,Collectors.counting()));
    
        accountsByType.forEach((type, count) -> 
        System.out.printf("%s accounts: %d%n", type, count));
    }
    
    /**
     * Transfer money between accounts
     * @param fromAccountNumber Source account number
     * @param toAccountNumber Destination account number
     * @param amount Amount to transfer
     * @return true if transfer successful, false otherwise
     */
    public boolean transferMoney(String fromAccountNumber, String toAccountNumber, double amount) {
        
        if (!accountExists(fromAccountNumber) || !accountExists(toAccountNumber)) {
            System.out.println("One or both accounts dont exist.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Transfer amount must be greater then zero.");
            return false;
        }

        Account fromAccount = findAccountByNumber(fromAccountNumber);
        Account toAccount = findAccountByNumber(toAccountNumber);

        if (fromAccount.getBalance() < amount) {
            System.out.println("Insufficient funds in source account.");
            return false;
        }

        boolean withdrawn = fromAccount.withdraw(amount);

        if (withdrawn) {
            boolean deposited = toAccount.deposit(amount);
            if (deposited) {
                return true;
            } else {
                fromAccount.deposit(amount);
                System.out.println("Deposit to the destination account failed. Refunded source Account.");
                return false;
            }

        } else {
            System.out.println("Withdrawal from source account failed.");
            return false;
        }
    }
    
    /**
     * Check if an account exists
     * @param accountNumber Account number to check
     * @return true if account exists, false otherwise
     */
    public boolean accountExists(String accountNumber) {
        return findAccountByNumber(accountNumber) != null;
    }
    
    /**
     * Get accounts with balance above a threshold
     * @param minBalance Minimum balance threshold
     * @return List of accounts with balance >= minBalance
     */
    public List<Account> getAccountsWithMinBalance(double minBalance) {
        
        List<Account> result = new ArrayList<>();
        for(Account acc : accounts) {
            if (acc.getBalance() >= minBalance) {
                result.add(acc);
            }
        }
        return result;
    }
    
    /**
     * Update account holder name
     * @param accountNumber Account to update
     * @param newName New account holder name
     * @return true if update successful, false if account not found
     */
    public boolean updateAccountHolderName(String accountNumber, String newName) {
        
        Account account = findAccountByNumber(accountNumber);

        if (account != null && newName != null && !newName.trim().isEmpty()) {
            account.setAccountHolderName(newName);
            return true;
        }
      
        return false;
    }
    
    // TODO: Consider adding more utility methods such as:
    // - getAccountsCreatedToday()
    // - getHighestBalanceAccount()
    // - getLowestBalanceAccount()
    // - exportAccountsToFile()
    // - importAccountsFromFile()
}
