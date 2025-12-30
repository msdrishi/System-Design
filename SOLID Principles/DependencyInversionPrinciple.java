/**
 * Dependency Inversion Principle (DIP)
 * Depend on abstractions, not concretions.
 */

// ❌ Bad: High-level depends on low-level
class EmailSender {
    public void send(String msg) {
    }
}

class NotificationService {
    private EmailSender emailSender = new EmailSender(); // Tight coupling

    public void notify(String msg) {
        emailSender.send(msg);
    }
}

// ✅ Good: Depend on abstraction
interface MessageSender {
    void send(String msg);
}

class EmailSender implements MessageSender {
    public void send(String msg) {
        System.out.println("Email: " + msg);
    }
}

class SMSSender implements MessageSender {
    public void send(String msg) {
        System.out.println("SMS: " + msg);
    }
}

class NotificationService {
    private MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender; // Dependency injection
    }

    public void notify(String msg) {
        sender.send(msg);
    }
}

public class DependencyInversionPrinciple {
    public static void main(String[] args) {
        // Usage
        NotificationService emailService = new NotificationService(new EmailSender());
        NotificationService smsService = new NotificationService(new SMSSender());

        emailService.notify("Hello via Email");
        smsService.notify("Hello via SMS");
    }
}