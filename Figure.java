package org.example;

public class Figure {
    private String fill;
    private String border;

    public Figure(String fill, String border) {
        this.fill = fill;
        this.border = border;
    }

    public String getBorder() {
        return border;
    }

    public String getFill() {
        return fill;
    }

}
