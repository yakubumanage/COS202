/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.5: Binary Search
 * Description: This program searches for a number
 * in a sorted array using binary search and
 * displays the number of comparisons performed.
 */
package Laboratory8;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchDemo {

    public static int binarySearch(int[] array, int target) {

        int low = 0;
        int high = array.length - 1;

        int comparisons = 0;

        while (low <= high) {

            int mid = (low + high) / 2;

            comparisons++;

            if (array[mid] == target) {

                System.out.println("Comparisons made: " + comparisons);

                return mid;
            }

            if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Comparisons made: " + comparisons);

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = {50, 10, 40, 20, 30, 70, 60};

        Arrays.sort(numbers);

        System.out.println("Sorted array: " + Arrays.toString(numbers));

        System.out.print("Enter number to search: ");

        int target = input.nextInt();

        int result = binarySearch(numbers, target);

        if (result != -1) {
            System.out.println("Number found at index: " + result);
        } else {
            System.out.println("Number not found.");
        }

        input.close();
    }
}