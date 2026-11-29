/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.5: Printing Patterns
 * Description: This program uses loops to print
 * right-angled star triangles, inverted star triangles
 * and number patterns.
 */
package Laboratory5;

public class Patterns {
    public static void main(String[] args) {

        // Right triangle star pattern
        System.out.println("Right Triangle:");

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Inverted triangle star pattern
        System.out.println("\nInverted Triangle:");

        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Number pattern
        System.out.println("\nNumber Pattern:");

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}