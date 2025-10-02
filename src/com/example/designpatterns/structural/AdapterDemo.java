package com.example.designpatterns.structural;

public class AdapterDemo {
    public static void main(String[] args) {
        LegacyPaymentSystem legacySystem = new LegacyPaymentSystem();
        PaymentProcessor processor = new LegacyPaymentAdapter(legacySystem);

        processor.processPayment(500.75);
    }
}
