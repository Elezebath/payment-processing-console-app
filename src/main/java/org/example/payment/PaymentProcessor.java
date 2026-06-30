package org.example.payment;

import org.example.model.Order;
import org.example.model.PaymentResult;

public class PaymentProcessor {
    public PaymentResult process(Order order, PaymentMethod paymentMethod){
        // prevent paying already paid orders
        if (order.isPaid()) {
            return new PaymentResult(false, "Order already paid");
        }
        // prevent paying empty orders
        if (order.getItems().isEmpty()) {
            return new PaymentResult(false, "Order is empty");
        }

        PaymentResult result = paymentMethod.pay(order.calculateTotal());

        if(result.isSuccessful()){
            order.markAsPaid();
        }

        return result;
    }
}
