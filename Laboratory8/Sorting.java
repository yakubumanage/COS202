/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.4: Sorting Algorithms
 * Description: This program demonstrates bubble sort
 * and selection sort using different arrays and
 * compares their results with Arrays.sort().
 */
package Laboratory8;

import java.util.Arrays;

public class Sorting {

    // Bubble Sort
    public static void bubbleSort(int[] array) {

        for (int i = 0; i < array.length - 1; i++) {

            for (int j = 0; j < array.length - 1 - i; j++) {

                if (array[j] > array[j + 1]) {

                    int temp = array[j];

                    array[j] = array[j + 1];

                    array[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort
    public static void selectionSort(int[] array) {

        for (int i = 0; i < array.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < array.length; j++) {

                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = array[i];

            array[i] = array[minIndex];

            array[minIndex] = temp;
        }
    }

    public static void testSorting(String type, int[] original) {

        int[] bubble = original.clone();
        int[] selection = original.clone();
        int[] builtIn = original.clone();

        bubbleSort(bubble);
        selectionSort(selection);
        Arrays.sort(builtIn);

        System.out.println("\n" + type + " data:");

        System.out.println("Original: " + Arrays.toString(original));

        System.out.println("Bubble Sort: " + Arrays.toString(bubble));

        System.out.println("Selection Sort: " + Arrays.toString(selection));

        System.out.println("Arrays.sort: " + Arrays.toString(builtIn));
    }

    public static void main(String[] args) {

        int[] sorted = {1, 2, 3, 4, 5};

        int[] reversed = {5, 4, 3, 2, 1};

        int[] random = {8, 3, 9, 1, 6};

        testSorting("Sorted", sorted);

        testSorting("Reversed", reversed);

        testSorting("Random", random);
    }
}