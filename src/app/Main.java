package app;

import calculator.Calculator;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(1, 2));
        System.out.println(calculator.sub(1, 2));
        System.out.println(calculator.mult(1, 2));
        try {
            System.out.println(calculator.div(1, 2));
        } catch (Exception error) {
            System.out.println(error.getMessage());
        }
        System.out.println(calculator.pow(1, 2));
        System.out.println(calculator.bin(1));
        System.out.println(calculator.hex(1));
        System.out.println(calculator.tetrate(1, 2));
    }
}