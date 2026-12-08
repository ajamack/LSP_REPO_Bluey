package org.howard.edu.lsp.finalexam.question1;

/** PayPal payment strategy. */
public class PayPalPayment implements PaymentStrategy {
    /** Returns the PayPal payment message. */
    public String pay(double amount) {
        return "PayPal payment: $" + amount;
    }
}