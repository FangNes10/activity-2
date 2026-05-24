/*
In-Class Activity (Student Starter with TODOs)
Part B: Circle Class (radius, area, circumference)

Goal:
Create a Circle class with a radius attribute that you can access and modify.
Calculate and display area and circumference.

Run:
  javac CircleLab_Starter.java
  java CircleLab_Starter
*/

class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Radius cannot be negative");
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}

public class CircleLab_Starter {

    // TODO 1: Create a Circle class BELOW (outside this class) with:
    // - private double radius;
    // - constructor Circle(double radius)
    // - getRadius(), setRadius(double radius)
    // - getArea(), getCircumference()

    public static void main(String[] args) {

        // TODO 2: Create a Circle object with radius 5.0
        Circle c = new Circle(5.0);

        // TODO 3: Print radius, area, circumference (2 decimals)
        System.out.printf("Radius: %.2f%n", c.getRadius());
        System.out.printf("Area: %.2f%n", c.getArea());
        System.out.printf("Circumference: %.2f%n", c.getCircumference());

        // TODO 4: Modify radius to 8.5 using setter, then print again
        c.setRadius(8.5);

        // TODO 5 (Challenge): Prevent negative radius in setter
    }
}
