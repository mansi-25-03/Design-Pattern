package com.example.designpatterns.creational;

public class FactoryDemo {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        Notification email = factory.createNotification("EMAIL");
        email.notifyUser("Factory Pattern: Sending email...");

        Notification sms = factory.createNotification("SMS");
        sms.notifyUser("Factory Pattern: Sending SMS...");
    }
}
