/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.3: Linear Search
 * Description: This program searches for a given
 * number in an array using the linear search method
 * and displays its index if found.
 */
package Laboratory8;

import java.util.Scanner;

public class LinearSearch {

    public static int indexOf(int[] array, int target) {

        for (int i = 0; i < array.length; i++) {

            if (array[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = {10, 20, 30, 40, 50, 60, 70};

        System.out.print("Enter a number to search: ");

        int target = input.nextInt();

        int position = indexOf(numbers, target);

        if (position != -1) {
            System.out.println("Number found at index: " + position);
            System.out.println("Position in array: " + (position + 1));
        } else {
            System.out.println("Number not found.");
        }

        input.close();
    }
}
