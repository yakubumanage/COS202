/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 2
 * Task 2.2: Circle Calculations
 * Description: This program calculates and displays
 * the area and circumference of a circle using
 * Math.PI and Math.pow().
 */
public class Circle {
    public static void main(String[] args) {
        double radius = 7.5;
        double area = Math.PI * Math.pow(radius, 2);
        double circumference = 2 * Math.PI * radius;
        System.out.println("Radius: " + radius);
        System.out.printf("Area: %.2f%n", area );
        System.out.printf("Circumference: %2f%n", circumference);
    }
}
