/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 2
 * Task 2.6: Swapping Two Variables
 * Description: This program swaps the values of
 * two integer variables using a third temporary variable
 * and displays the values before and after swapping.
 */
public class Swap {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        int temp = a;
        a = b;
        b = temp;

        System.out.println("a = " + a);
        System.out.println("b = " + b );
    }
}
