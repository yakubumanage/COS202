/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 4
 * Task 4.5: Triangle Classification
 * Description: This program accepts three side lengths
 * and checks whether they can form a valid triangle.
 * It then identifies the triangle as equilateral,
 * isosceles or scalene.
 */
import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side: ");
        int a = input.nextInt();

        System.out.print("Enter second side: ");
        int b = input.nextInt();

        System.out.print("Enter third side: ");
        int c = input.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a >= b + c || b >= a + c || c >= a + b) {

            System.out.println("These sides do not form a triangle");

        } else if (a == b && b == c) {
            System.out.println("Equilateral triangle");

        } else if (a == b || a == c || b == c) {
            System.out.println("Isosceles triangle");

        } else {
            System.out.println("Scalene triangle");
        }

        input.close();
    }
}