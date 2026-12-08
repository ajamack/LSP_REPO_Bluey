package org.howard.edu.lsp.finalexam.question1;

/** Credit Card payment strategy. */
public class CreditCardPayment implements PaymentStrategy {
    /**                                         
     * Processes a Credit Card payment.
     * @param amount the payment amount
     * @return the Credit Card payment message
     */
    @Override                                     // NEW
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}