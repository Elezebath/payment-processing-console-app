package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String customerName;
    private final List<OrderItem> items;
    private OrderStatus status;
    private Discount discount = new NoDiscount();

    public Order(Builder builder) {
        this.customerName = builder.customerName;
        this.items = builder.items;
        this.status = OrderStatus.NEW;
    }

    public void addItem(OrderItem item){
        // prevent adding items if order is already paid
        if(isPaid()) {
            System.out.println("Cannot add new items; Order already paid.");
            return;
        }
        items.add(item);
    }

    public double calculateTotal(){
        // calculate total from all order items (including discounts)
        double total = 0;
        for(OrderItem item: items) total += item.getPrice();

        // apply discount and return
        return discount.apply(total);
    }

    public void markAsPaid(){
        // validate order is not empty
        if(items.isEmpty()) {
            System.out.println("Your cart is empty. Kindly add items before proceeding to payment.");
            return;
        }
        // prevent adding items if order is already paid
        if(isPaid()) {
            System.out.println("Order already paid.");
            return;
        }
        this.status = OrderStatus.PAID;
    }

    public void applyDiscount(Discount discount){
        this.discount = discount;
    }

    public boolean isPaid(){
        return this.status == OrderStatus.PAID;
    }

    public List<OrderItem> getItems() {
        return items;
    }
    public String getCustomerName() {
        return customerName;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public static Builder builder(){
        return new Builder();
    }
    public static class Builder{
        private String customerName;
        private List<OrderItem> items = new ArrayList<>();
        public Builder customerName(String customerName){
            this.customerName = customerName;
            return this;
        }
        public Builder addItem(OrderItem item){
            this.items.add(item);
            return this;
        }
        public Order build(){
            // validate customerName
            if(customerName == null || customerName.isEmpty()) {
                System.out.println("Customer name cannot be empty.");
            }
            return new Order(this);
        }
    }
}
