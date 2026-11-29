/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.2: Reversing an Array
 * Description: This program displays an array
 * in reverse order and creates a reversed copy
 * without modifying the original array.
 */
package Laboratory8;

public class ReverseCopy {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println("\n\nArray in reverse order:");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        int[] reversed = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }

        System.out.println("\n\nReversed copy:");

        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i] + " ");
        }

        System.out.println("\n\nOriginal array remains unchanged:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}