/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 6
 * Task 6.1 and 6.3: Rectangle Class and Data Validation
 * Description: This program creates Rectangle objects,
 * calculates their area and perimeter, and validates
 * length and width to prevent negative values.
 */
package Laboratory6;

public class Rectangle {

    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    // Setters with validation
    public void setLength(double length) {
        if (length >= 0) {
            this.length = length;
        } else {
            System.out.println("Invalid length! Negative values are not allowed.");
        }
    }

    public void setWidth(double width) {
        if (width >= 0) {
            this.width = width;
        } else {
            System.out.println("Invalid width! Negative values are not allowed.");
        }
    }

    // Getters
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    // Calculate area
    public double area() {
        return length * width;
    }

    // Calculate perimeter
    public double perimeter() {
        return 2 * (length + width);
    }

    // Main method
    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle(10, 5);
        Rectangle rectangle2 = new Rectangle(8, 4);

        System.out.println("Rectangle 1");
        System.out.println("Length: " + rectangle1.getLength());
        System.out.println("Width: " + rectangle1.getWidth());
        System.out.println("Area: " + rectangle1.area());
        System.out.println("Perimeter: " + rectangle1.perimeter());

        System.out.println("\nRectangle 2");
        System.out.println("Length: " + rectangle2.getLength());
        System.out.println("Width: " + rectangle2.getWidth());
        System.out.println("Area: " + rectangle2.area());
        System.out.println("Perimeter: " + rectangle2.perimeter());

        // Testing invalid values
        System.out.println("\nTesting invalid values:");

        rectangle1.setLength(-5);
        rectangle1.setWidth(-3);

        System.out.println("Length after validation: " + rectangle1.getLength());
        System.out.println("Width after validation: " + rectangle1.getWidth());
    }
}