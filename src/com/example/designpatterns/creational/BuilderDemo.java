package com.example.designpatterns.creational;

public class BuilderDemo {
    public static void main(String[] args) {
        UserProfile user = new UserProfileBuilder()
                .setName("Alice")
                .setEmail("alice@example.com")
                .setAge(25)
                .setPhone("123-456-7890")
                .build();

        System.out.println("User Profile Built with Builder Pattern:");
        System.out.println(user);
    }
}
