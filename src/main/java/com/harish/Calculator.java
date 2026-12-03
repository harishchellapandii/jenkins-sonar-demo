package com.harish;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        int unused = 0;
        try {
            return a / b;
        } catch (Exception e) {
        }
        return 0;
    }
}
