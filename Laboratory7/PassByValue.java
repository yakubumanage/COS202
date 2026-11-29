/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 7
 * Task 7.4: Passing Arguments by Value
 * Description: This program demonstrates Java's
 * pass-by-value mechanism using a swap method
 * and shows that the original variables remain unchanged.
 */
package Laboratory7;

public class PassByValue {

    public static void swap(int a, int b) {

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Inside swap method:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    public static void main(String[] args) {

        int x = 10;
        int y = 20;

        System.out.println("Before swapping:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        swap(x, y);

        System.out.println("\nAfter swapping:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}