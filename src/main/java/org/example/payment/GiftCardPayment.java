package org.example.payment;

import org.example.model.PaymentResult;

public class GiftCardPayment extends PaymentMethod{
    private final String code;
    private double balance;

    public GiftCardPayment(String code, double balance) {
        super("GiftCard");
        this.code = code;
        this.balance = balance;
    }

    @Override
    public PaymentResult processPayment(double amount){
        // basic validations
        if (amount <= 0){
            return new  PaymentResult(false, "Amount must be greater than zero.");
        }
        if (code == null || code.isEmpty()) {
            return new PaymentResult(false, "Code cannot be empty");
        }
        if(amount > balance) {
            return new PaymentResult(false, "Insufficient balance");
        }
        balance -= amount;
        return new PaymentResult(true, "Paid " + amount + " using gift card");
    }
}
