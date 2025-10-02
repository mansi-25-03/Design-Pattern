package com.example.designpatterns.behavioral;

import java.util.Scanner;

public class StrategyDemo {
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter payment method (card/upi): ");
            String method = scanner.nextLine().trim();
            System.out.print("Enter amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            PaymentStrategy strategy = switch (method.toLowerCase()) {
                case "card" -> new CreditCardStrategy("1234-5678");
                case "upi" -> new UPIStrategy("user@upi");
                default -> null;
            };

            if (strategy != null) strategy.pay(amount);
            else System.out.println("Unknown payment method");
        }
    }
}
