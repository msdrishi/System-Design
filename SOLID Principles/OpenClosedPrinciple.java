/**
 * Open/Closed Principle (OCP)
 * Open for extension, closed for modification.
 */

// ❌ Bad: Need to modify for new payment types
class PaymentProcessor {
    public void processPayment(String type, double amount) {
        if (type.equals("credit")) {
            // Credit card logic
        } else if (type.equals("paypal")) {
            // PayPal logic
        }
        // Adding new type requires modifying this class
    }
}

// ✅ Good: Use polymorphism
interface PaymentMethod {
    void pay(double amount);
}

class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Credit Card");
    }
}

class PayPalPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via PayPal");
    }
}

class CryptoPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Crypto");
    }
}

class PaymentProcessor {
    public void process(PaymentMethod method, double amount) {
        method.pay(amount); // No modification needed for new types
    }
}

public class OpenClosedPrinciple {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new CreditCardPayment(), 100.0);
        processor.process(new PayPalPayment(), 50.0);
        processor.process(new CryptoPayment(), 75.0);
    }
}