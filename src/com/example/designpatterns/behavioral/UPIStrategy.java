package com.example.designpatterns.behavioral;

public class UPIStrategy implements PaymentStrategy {
    private final String upiId;

    public UPIStrategy(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI ID " + upiId);
    }
}
