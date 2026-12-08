A. Pattern Identification (2 Points)

I chose the Strategy pattern. PaymentStrategy is the strategy interface with one method: pay (double amount). CreditCardPayment, PayPalPayment, and BankTransferPayment are the concrete strategies. PaymentProcessor is the context and stores the current strategy.  setPaymentType() picks a strategy from the map and processPayment() calls strategy.pay(amount).

B. Design Justification

The original code used if/else statements, so every new payment type meant editing processPayment(). With the updated code, each payment type has its own class. processPayment() merely delegates now. This means that new payments types can be added without changing existing classes or processPayment(). This follows the Open/Closed Principle. 

D. Requirements Evolution 

Add: ApplyPayPayment and GooglePayPayment class that implements PaymentStrategy
Modify: PaymentProcessor constructor to include strategies.put ("APPLEPAY"/"GOOGLEPAY", new "" payment());
Unchanged: PaymentStrategy, CreditCardPayment, PayPalPayment or BankTransferPayment
