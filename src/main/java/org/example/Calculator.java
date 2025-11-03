package org.example;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        System.out.println("Привет! Hello! Student: Софья Хамицаева, BSUIR, Variant 1");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("add: " + add(a,b));
        System.out.println("sub: " + sub(a,b));
        System.out.println("mul: " + mul(a,b));
        try {
            System.out.println("div: " + div(a,b));
        } catch (IllegalArgumentException e) {
            System.out.println("div: error - " + e.getMessage());
        }
    }

    public static double add(double x, double y) { return x + y; }
    public static double sub(double x, double y) { return x - y; }
    public static double mul(double x, double y) { return x * y; }
    public static double div(double x, double y) {
        if (y == 0) throw new IllegalArgumentException("Division by zero");
        return x / y;
    }
}
