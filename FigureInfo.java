package org.example;

public class FigureInfo {
    public static void main(String[] args) {
        Circle circle1 = new Circle("Red", "Black", 5f);
        Circle circle2 = new Circle("Blue", "Navy", 2.5f);
        Circle circle3 = new Circle("Yellow", "Gray", 10f);
        Circle circle4 = new Circle("Green", "DarkGreen", 7.2f);
        Circle circle5 = new Circle("White", "Purple", 1.8f);

        Circle[] circles = {circle1, circle2, circle3, circle4, circle5};

        Rectangle rectangle1 = new Rectangle("Blue", "Black", 4d, 6d);
        Rectangle rectangle2 = new Rectangle("Teal", "DarkSlateGray", 10d, 3d);
        Rectangle rectangle3 = new Rectangle("Orange", "Brown", 2.5d, 8.5d);
        Rectangle rectangle4 = new Rectangle("LightGray", "Charcoal", 12d, 12d);
        Rectangle rectangle5 = new Rectangle("Pink", "Maroon", 5.5d, 7d);

        Rectangle[] rectangles = {rectangle1, rectangle2, rectangle3, rectangle4, rectangle5};

        Triangle triangle1 = new Triangle("Green", "Black", 3d, 4d, 5d);
        Triangle triangle2 = new Triangle("Cyan", "DarkBlue", 6d, 6d, 6d);
        Triangle triangle3 = new Triangle("Gold", "SaddleBrown", 5.3d, 5d, 8.2d);
        Triangle triangle4 = new Triangle("Lavender", "Indigo", 7.2d, 9d, 12.3d);
        Triangle triangle5 = new Triangle("Coral", "DarkRed", 2.5d, 4, 4.5d);

        Triangle[] triangles = {triangle1, triangle2, triangle3, triangle4, triangle5};

        for (Circle circle : circles) {
            System.out.println("Заливка - " + circle.getFill());
            System.out.println("Цвет границы - " + circle.getBorder());
            circle.countArea();
            circle.countPerimetr();
            System.out.println(" ");
        }

        for (Rectangle rectangle : rectangles){
            System.out.println("Заливка - " + rectangle.getFill());
            System.out.println("Цвет границы - " + rectangle.getBorder());
            rectangle.countArea();
            rectangle.countPerimetr();
            System.out.println(" ");
        }

        for (Triangle triangle : triangles) {
            System.out.println("Заливка - " + triangle.getFill());
            System.out.println("Цвет границы - " + triangle.getBorder());
            triangle.countArea();
            triangle.countPerimetr();
            System.out.println(" ");
        }

    }
}
