package com.example.designpatterns.creational;

public class UserProfileBuilder {
    private String name;
    private String email;
    private int age;
    private String phone;

    public UserProfileBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public UserProfileBuilder setEmail(String email) {
        this.email = email;
        return this;
    }

    public UserProfileBuilder setAge(int age) {
        this.age = age;
        return this;
    }

    public UserProfileBuilder setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public UserProfile build() {
        return new UserProfile(name, email, age, phone);
    }
}
