package org.howard.edu.lsp.finalexam.question1;

/** Strategy interface for a payment method. */
public interface PaymentStrategy {
    /**                                        
     * Processes a payment for the given amount.
     * @param amount the payment amount
     * @return the payment message
     */
    String pay(double amount);
}