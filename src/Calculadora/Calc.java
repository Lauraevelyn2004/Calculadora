package Calculadora;

import java.util.ArrayList;

import java.util.List;

public class Calc {
    private List<String> history;

    public Calc() {
        this.history = new ArrayList<>();
    }

    public double sum(double a, double b) {
        double result = a + b;
        saveOperation(a + " + " + b + " = " + result);
        return result;
    }

    public double subtract(double a, double b) {
        double result = a - b;
        saveOperation(a + " - " + b + " = " + result);
        return result;
    }

    public double multiply(double a, double b) {
        double result = a * b;
        saveOperation(a + " * " + b + " = " + result);
        return result;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            saveOperation("Error: division by zero");
            throw new ArithmeticException("Cannot divide by zero");
        }
        double result = a / b;
        saveOperation(a + " / " + b + " = " + result);
        return result;
    }

    public int mod(int a, int b) {
        int result = a % b;
        saveOperation(a + " % " + b + " = " + result);
        return result;
    }

    public long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        saveOperation(n + "! = " + result);
        return result;
    }

    public String decimalToBinary(int n) {
        String result = Integer.toBinaryString(n);
        saveOperation(n + " (dec) = " + result + " (bin)");
        return result;
    }

    public String decimalToHex(int n) {
        String result = Integer.toHexString(n).toUpperCase();
        saveOperation(n + " (dec) = " + result + " (hex)");
        return result;
    }

    public double addPercent(double n, double x) {
        double result = n + (n * (x / 100));
        saveOperation(n + " + " + x + "% = " + result);
        return result;
    }

    public double subtractPercent(double n, double x) {
        double result = n - (n * (x / 100));
        saveOperation(n + " - " + x + "% = " + result);
        return result;
    }

    public double percentOf(double n, double x) {
        double result = (x / 100) * n;
        saveOperation(x + "% of " + n + " = " + result);
        return result;
    }

    private void saveOperation(String operation) {
        history.add(operation);
    }

    public void showHistory() {
        System.out.println("\nHistory of operations:");
        for (String op : history) {
            System.out.println(op);
        }
    }
}
