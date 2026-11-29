/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.1: Counting Numbers
 * Description: This program uses loops to print
 * numbers from 1 to 20 and displays even numbers
 * in descending order from 20 to 2.
 */package Laboratory5;

public class Counting {
    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for (int i = 20; i >= 2; i -= 2) {
            System.out.print(i + " ");
        }

        System.out.println();
    }
}