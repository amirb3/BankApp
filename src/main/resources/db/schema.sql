-- BankApp MySQL Database Schema
-- Learning Exercise: Complete this SQL skeleton to create your database structure
-- Follow the TODO comments to implement each part

-- =======================================================================================
-- STEP 1: CREATE DATABASE
-- =======================================================================================
-- TODO: Create a database named 'bankapp' (use IF NOT EXISTS for safety)
-- TODO: Switch to use the bankapp database
-- Hint: CREATE DATABASE IF NOT EXISTS ____;
--       USE ____;




-- =======================================================================================
-- STEP 2: DROP EXISTING TABLES (for clean setup)
-- =======================================================================================
-- TODO: Drop tables in correct order (transactions first, then accounts - why?)
-- Hint: DROP TABLE IF EXISTS table_name;




-- =======================================================================================
-- STEP 3: CREATE ACCOUNTS TABLE
-- =======================================================================================
-- TODO: Create the accounts table with the following columns:
-- 
-- Column Name          | Data Type     | Constraints
-- --------------------|---------------|------------------------------------------
-- account_number      | VARCHAR(20)   | PRIMARY KEY
-- account_holder_name | VARCHAR(100)  | NOT NULL
-- account_type        | VARCHAR(50)   | NOT NULL  
-- balance             | DECIMAL(15,2) | NOT NULL, DEFAULT 0.00
-- created_date        | TIMESTAMP     | DEFAULT CURRENT_TIMESTAMP
-- updated_date        | TIMESTAMP     | DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
--
-- TODO: Add these indexes for better performance:
-- - Index on account_holder_name (for searching by name)
-- - Index on account_type (for filtering by type) 
-- - Index on balance (for balance queries)
-- Hint: INDEX idx_name (column_name)

CREATE TABLE accounts (
    -- TODO: Add account_number column (PRIMARY KEY)
    
    -- TODO: Add account_holder_name column
    
    -- TODO: Add account_type column
    
    -- TODO: Add balance column with default value
    
    -- TODO: Add created_date column with auto timestamp
    
    -- TODO: Add updated_date column with auto update timestamp
    
    -- TODO: Add indexes for performance
    
);


-- =======================================================================================
-- STEP 4: CREATE TRANSACTIONS TABLE (for future transaction history)
-- =======================================================================================
-- TODO: Create the transactions table with the following columns:
--
-- Column Name       | Data Type     | Constraints
-- ------------------|---------------|------------------------------------------
-- transaction_id    | BIGINT        | AUTO_INCREMENT PRIMARY KEY
-- account_number    | VARCHAR(20)   | NOT NULL, FOREIGN KEY to accounts
-- transaction_type  | ENUM          | Values: 'DEPOSIT', 'WITHDRAWAL', 'TRANSFER_OUT', 'TRANSFER_IN'
-- amount            | DECIMAL(15,2) | NOT NULL
-- balance_after     | DECIMAL(15,2) | NOT NULL (balance after this transaction)
-- description       | VARCHAR(255)  | Optional description
-- related_account   | VARCHAR(20)   | For transfers (which account money went to/from)
-- transaction_date  | TIMESTAMP     | DEFAULT CURRENT_TIMESTAMP
--
-- TODO: Add FOREIGN KEY constraint linking to accounts table
-- TODO: Add these indexes:
-- - Combined index on (account_number, transaction_date)
-- - Index on transaction_type
-- - Index on transaction_date
-- Hint: FOREIGN KEY (column) REFERENCES other_table(column) ON DELETE CASCADE

CREATE TABLE transactions (
    -- TODO: Add transaction_id column (auto increment primary key)
    
    -- TODO: Add account_number column (foreign key)
    
    -- TODO: Add transaction_type column (use ENUM with the 4 types)
    
    -- TODO: Add amount column
    
    -- TODO: Add balance_after column
    
    -- TODO: Add description column (nullable)
    
    -- TODO: Add related_account column (for transfers)
    
    -- TODO: Add transaction_date column with auto timestamp
    
    -- TODO: Add foreign key constraint to accounts table
    
    -- TODO: Add indexes for performance
    
);


-- =======================================================================================
-- STEP 5: INSERT SAMPLE DATA
-- =======================================================================================
-- TODO: Insert 3-5 sample accounts for testing
-- Include different account types: Checking, Savings, Business
-- Use account numbers starting from 1000000001
-- Hint: INSERT INTO table_name (col1, col2, col3) VALUES (val1, val2, val3);

-- TODO: Insert sample accounts here




-- TODO: Insert sample transactions for the accounts you created above
-- Include different transaction types: DEPOSIT, WITHDRAWAL
-- Make sure the balance_after values make sense
-- Hint: Match the account_number to accounts you created above

-- TODO: Insert sample transactions here




-- =======================================================================================
-- STEP 6: VERIFICATION QUERIES
-- =======================================================================================
-- TODO: Add queries to verify your database was created correctly

-- TODO: Show all tables in the database
-- Hint: SHOW TABLES;


-- TODO: Describe the structure of the accounts table
-- Hint: DESCRIBE table_name;


-- TODO: Describe the structure of the transactions table


-- TODO: Select all accounts to verify sample data
-- Hint: SELECT * FROM table_name;


-- TODO: Select all transactions to verify sample data


-- TODO: Write a query to show accounts with balance > 1000


-- TODO: Write a query to count accounts by type
-- Hint: SELECT account_type, COUNT(*) FROM accounts GROUP BY account_type;


-- =======================================================================================
-- LEARNING QUESTIONS (Answer these in comments):
-- =======================================================================================
-- 1. Why do we drop the transactions table before the accounts table?
-- Answer: 

-- 2. What is the purpose of the DECIMAL(15,2) data type for money amounts?
-- Answer: 

-- 3. Why do we use ENUM for transaction_type instead of VARCHAR?
-- Answer: 

-- 4. What does ON DELETE CASCADE mean in the foreign key constraint?
-- Answer: 

-- 5. Why do we create indexes on certain columns?
-- Answer: 
