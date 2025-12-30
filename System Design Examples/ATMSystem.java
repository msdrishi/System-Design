
/**
 * ATM System Design
 */

import java.util.*;

class Account {
    private String accountNumber;
    private double balance;
    private String pin;

    public Account(String number, String pin, double initialBalance) {
        this.accountNumber = number;
        this.pin = pin;
        this.balance = initialBalance;
    }

    public boolean validatePin(String inputPin) {
        return pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

class Card {
    private String cardNumber;
    private String accountNumber;

    public Card(String cardNum, String accNum) {
        this.cardNumber = cardNum;
        this.accountNumber = accNum;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

class ATM {
    private Map<String, Account> accounts;
    private Account currentAccount;

    public ATM() {
        accounts = new HashMap<>();
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public boolean insertCard(Card card, String pin) {
        Account account = accounts.get(card.getAccountNumber());
        if (account != null && account.validatePin(pin)) {
            currentAccount = account;
            return true;
        }
        return false;
    }

    public double checkBalance() {
        if (currentAccount == null)
            return -1;
        return currentAccount.getBalance();
    }

    public boolean withdraw(double amount) {
        if (currentAccount == null)
            return false;
        return currentAccount.withdraw(amount);
    }

    public void deposit(double amount) {
        if (currentAccount != null) {
            currentAccount.deposit(amount);
        }
    }

    public void ejectCard() {
        currentAccount = null;
    }
}

public class ATMSystem {
    public static void main(String[] args) {
        ATM atm = new ATM();
        Account account = new Account("123456", "1234", 1000.0);
        atm.addAccount(account);

        Card card = new Card("9876-5432", "123456");

        // ATM operations
        if (atm.insertCard(card, "1234")) {
            System.out.println("Balance: " + atm.checkBalance());

            boolean withdrawn = atm.withdraw(100);
            System.out.println("Withdrawal successful: " + withdrawn);

            atm.deposit(50);
            System.out.println("New balance: " + atm.checkBalance());

            atm.ejectCard();
        }
    }
}