package org.howard.edu.lsp.finalexam.question1;

/** Bank Transfer payment strategy. */
public class BankTransferPayment implements PaymentStrategy {
    /** Returns the Bank Transfer payment message. */
    public String pay(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}