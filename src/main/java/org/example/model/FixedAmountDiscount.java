package org.example.model;


public class FixedAmountDiscount {
    private final Integer amount;

    public FixedAmountDiscount(Integer amount) {
        this.amount = amount;
    }

    // 'apply' formula: Math.max(0,originalAmount - amount)
    public double apply(double originalAmount) {
        return Math.max(0,originalAmount - amount);
    }
}
