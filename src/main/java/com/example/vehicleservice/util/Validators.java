package com.example.vehicleservice.util;

public class Validators {
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
