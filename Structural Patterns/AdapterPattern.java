/**
 * Adapter Design Pattern
 * Convert interface of a class into another interface.
 */

// Old payment system
class OldPaymentSystem {
    public void makePayment(String account, double amount) {
        System.out.println("Old system: Paid " + amount);
    }
}

// New interface
interface PaymentProcessor {
    void pay(String cardNumber, double amount);
}

// Adapter
class PaymentAdapter implements PaymentProcessor {
    private OldPaymentSystem oldSystem;

    public PaymentAdapter(OldPaymentSystem oldSystem) {
        this.oldSystem = oldSystem;
    }

    public void pay(String cardNumber, double amount) {
        String account = convertCardToAccount(cardNumber);
        oldSystem.makePayment(account, amount);
    }

    private String convertCardToAccount(String cardNumber) {
        return "ACC_" + cardNumber;
    }
}

public class AdapterPattern {
    public static void main(String[] args) {
        // Usage
        PaymentProcessor processor = new PaymentAdapter(new OldPaymentSystem());
        processor.pay("1234-5678", 100.0);
    }
}