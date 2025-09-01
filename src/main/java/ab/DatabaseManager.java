package ab;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

/**
 * DatabaseManager class - manages MySQL database connections
 * Learning concepts: JDBC, connection management, properties files, resource management
 * 
 * TODO: Complete the methods below to establish and manage database connections
 */
public class DatabaseManager {
    
    // TODO: Add private static fields for database connection info
    // Hint: You'll need host, port, database name, username, password
    
    
    // TODO: Add a private static Connection field to hold the current connection
    
    
    // TODO: Add a static block to load database properties on class initialization
    static {
        // TODO: Call loadProperties() method here
        
    }
    
    /**
     * Load database configuration from properties file
     * TODO: Complete this method to read database.properties file
     */
    private static void loadProperties() {
        // TODO: Create a Properties object
        
        // TODO: Try to load the database.properties file from resources
        // Hint: Use getClass().getResourceAsStream("/database.properties")
        try {
            
            // TODO: Load properties from the input stream
            
            // TODO: Get each property and assign to static fields
            // Example: host = properties.getProperty("db.host");
            
            
        } catch (IOException e) {
            System.err.println("Error loading database properties: " + e.getMessage());
            // TODO: Set default values if properties file can't be loaded
            
        }
    }
    
    /**
     * Get a connection to the MySQL database
     * TODO: Complete this method to establish a database connection
     * @return Connection object or null if connection fails
     */
    public static Connection getConnection() {
        // TODO: Check if connection is null or closed, create new connection if needed
        try {
            
            // TODO: Build the JDBC URL
            // Format: "jdbc:mysql://host:port/database"
            String url = "";
            
            // TODO: Create connection using DriverManager
            // Hint: DriverManager.getConnection(url, username, password)
            
            
            System.out.println("Database connection established successfully!");
            return null; // TODO: Return the actual connection
            
        } catch (SQLException e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Close the database connection
     * TODO: Complete this method to properly close the connection
     */
    public static void closeConnection() {
        // TODO: Check if connection is not null and not already closed
        
        try {
            // TODO: Close the connection
            
            System.out.println("Database connection closed.");
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
    
    /**
     * Test the database connection
     * TODO: Complete this method to test if database connection works
     * @return true if connection successful, false otherwise
     */
    public static boolean testConnection() {
        // TODO: Try to get a connection and execute a simple query
        // Hint: Use "SELECT 1" as a simple test query
        
        try {
            // TODO: Get connection
            
            // TODO: Create a Statement and execute "SELECT 1"
            
            // TODO: If query executes successfully, return true
            
            return false; // TODO: Remove this line when implemented
            
        } catch (SQLException e) {
            System.err.println("Database connection test failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Initialize the database (create tables if they don't exist)
     * TODO: This is an advanced method - implement after completing the basic methods
     * @return true if initialization successful
     */
    public static boolean initializeDatabase() {
        // TODO: Advanced - read and execute the schema.sql file
        // This method would read your schema.sql and execute it
        // For now, just return true - we'll implement this later
        
        System.out.println("Database initialization - to be implemented later");
        return true;
    }
    
    /**
     * Get database connection information (for debugging)
     * TODO: Complete this method to display current database settings
     */
    public static void printConnectionInfo() {
        System.out.println("=== Database Connection Info ===");
        // TODO: Print the database host, port, database name, username (NOT password!)
        
    }
    
    // TODO: Add any additional utility methods you might need
    // Examples:
    // - isConnectionValid()
    // - reconnect()
    // - getConnectionMetadata()
}
