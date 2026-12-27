package org.example;

public class Circle extends Figure implements Counting {
    private float r;
    private final float π = 3.14f;

    public Circle(String fill, String border, float r) {
        super(fill, border);
        this.r = Math.abs(r);
    }


    public float getR() {
        return r;
    }

    @Override
    public void countPerimetr() {
        float P = 2 * π * r;
        System.out.println("P = " + P);
    }

    @Override
    public void countArea() {
        float S = π * (r * r);
        System.out.println("S = " + S);
    }
}
