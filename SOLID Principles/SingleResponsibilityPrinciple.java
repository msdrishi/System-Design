/**
 * Single Responsibility Principle (SRP)
 * A class should have only one reason to change.
 */

// ❌ Bad: Multiple responsibilities
class User {
    public void saveUser() {
        /* DB logic */ }

    public void sendEmail() {
        /* Email logic */ }

    public void generateReport() {
        /* Report logic */ }
}

// ✅ Good: Single responsibility
class User {
    private String name;
    private String email;
    // Only user data
}

class UserRepository {
    public void save(User user) {
        /* DB logic */ }
}

class EmailService {
    public void sendEmail(User user) {
        /* Email logic */ }
}

class ReportService {
    public void generateReport(User user) {
        /* Report logic */ }
}

public class SingleResponsibilityPrinciple {
    public static void main(String[] args) {
        System.out.println("Single Responsibility Principle Demo");
    }
}