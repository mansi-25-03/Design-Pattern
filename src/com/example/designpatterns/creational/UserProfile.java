package com.example.designpatterns.creational;

public class UserProfile {
    private final String name;
    private final String email;
    private final int age;
    private final String phone;

    public UserProfile(String name, String email, int age, String phone) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "UserProfile {" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", phone='" + phone + '\'' +
                '}';
    }
}
