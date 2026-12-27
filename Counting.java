package org.example;

public interface Counting {

    void countPerimetr();

    void countArea();

    default double calcPerimetr(double r) {
        return 2 * Math.PI * r;
    }

    default double calcPerimetr(double a, double b) {
        return 2 * (a + b);
    }

    default double calcPerimetr(double a, double b, double c) {
        return a + b + c;
    }

}
