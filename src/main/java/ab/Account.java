package ab;

/**
 * Basic Account class - implement the methods to learn Java fundamentals
 */
public class Account {
    private final String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    
    private static long accountNumberGenerator = 1000000000L;
        
    public Account(String accountHolderName, String accountType, double initialBalance) {
        this.accountNumber = String.valueOf(accountNumberGenerator++);
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = initialBalance;
    }
        
    public Account(String accountHolderName, String accountType) {        
        this(accountHolderName, accountType, 0.0);
    }
        
    public String getAccountNumber() {        
        return accountNumber;
    }
    
    public String getAccountHolderName() {        
        return accountHolderName;
    }
    
    public double getBalance() {        
        return this.balance;
    }
    
    public String getAccountType() {        
        return accountType;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
        
    public boolean deposit(double amount) {        

        if(amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit was successful.");
            return true;
        } else {
            System.out.println("Error: Amount has to be greater than 0."); 
        }


        return false;
    }    
    
    public boolean withdraw(double amount) {        

        if(amount > 0 && amount < balance) {
            balance -= amount;
            System.out.println("Withdraw was successful.");
            return true;
        } else if(amount > balance) {
            System.out.println("Insufficient Funds.");            
        } else {
            System.out.println("Withdraw has to be above 0.");  
        }
        return false;
    }
    
    
    public void displayAccountInfo() {        
        System.out.printf("Account Number: %s\nAccount Holder: %s\nAccount Type: %s\nBalance: %.2f\n",
        accountNumber, accountHolderName, accountType, balance);
    }
        
    @Override
    public String toString() {        
        return String.format("Account[%s] - %s (%s): %.2f", accountNumber, accountHolderName, accountType, balance);
    }
}
