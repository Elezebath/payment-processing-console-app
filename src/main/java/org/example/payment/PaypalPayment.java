package org.example.payment;

import org.example.model.PaymentResult;

public class PaypalPayment extends PaymentMethod {
    private final String email;

    public PaypalPayment(String email) {
        super("PayPal");
        this.email = email;
    }

    @Override
    public PaymentResult processPayment(double amount) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if(email == null || email.isEmpty() || !email.matches(emailRegex)) {
            return new PaymentResult(false, "Invalid email.");
        }
        return new PaymentResult(true, "Paid " + amount + " using PayPal");
    }
}
