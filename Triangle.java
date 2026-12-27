package org.example;

public class Triangle extends Figure implements Counting {
    private double a;
    private double b;
    private double c;

    public Triangle(String fill, String border, double a, double b, double c) {
        super(fill, border);
        this.a = Math.abs(a);
        this.b = Math.abs(b);
        this.c = Math.abs(c);
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    @Override
    public void countPerimetr() {
//        double P = a + b + c;
//        System.out.println("P = " + P);
        System.out.printf("P = %.2f%n", calcPerimetr(a, b, c));
    }

    @Override
    public void countArea() {
        double p = (a + b + c) / 2;
        double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        System.out.printf("S = %.2f%n", S);
    }

}
