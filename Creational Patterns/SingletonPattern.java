/**
 * Singleton Design Pattern
 * Only one instance of a class.
 */

class DatabaseConnection {
    private static DatabaseConnection instance;

    private DatabaseConnection() {
        // Private constructor
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }
}

public class SingletonPattern {
    public static void main(String[] args) {
        // Usage
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        // db1 == db2 (same instance)

        System.out.println("Same instance: " + (db1 == db2));
        db1.query("SELECT * FROM users");
    }
}