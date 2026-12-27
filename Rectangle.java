package org.example;

public class Rectangle extends Figure implements Counting {
    private double a;
    private double b;

    public Rectangle(String fill, String border, double a, double b) {
        super(fill, border);
        this.a = Math.abs(a);
        this.b = Math.abs(b);
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    @Override
    public void countPerimetr() {
        double P = 2 * (a + b);
        System.out.println("P = " + P);
    }

    @Override
    public void countArea() {
        double S = a * b;
        System.out.println("S = " + S);
    }
}