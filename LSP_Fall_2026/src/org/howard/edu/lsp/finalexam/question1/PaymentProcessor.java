package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Map;

/** Context class that uses the selected payment strategy. */
public class PaymentProcessor {
    private Map<String, PaymentStrategy> strategies = new HashMap<>();
    private PaymentStrategy strategy;

    /** Creates a processor and registers the supported payment strategies. */
    public PaymentProcessor() {
        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**                                          
     * Selects a payment strategy by name (case-insensitive).
     * @param paymentType "CREDIT", "PAYPAL", or "BANK"
     * @throws IllegalArgumentException if the payment type is unsupported
     */
    public void setPaymentType(String paymentType) {
        PaymentStrategy s = (paymentType == null) ? null              // CHANGED (null check)
                : strategies.get(paymentType.toUpperCase());
        if (s == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        strategy = s;
    }

    /**                                           
     * Processes a payment using the selected strategy.
     * @param amount the payment amount
     * @return the payment message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("No payment type selected");
        }
        return strategy.pay(amount);
    }
}