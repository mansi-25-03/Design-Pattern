package com.example.designpatterns.util;

public final class Validation {
    private Validation() {}

    public static void requireNonEmpty(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must not be empty");
        }
    }
}
