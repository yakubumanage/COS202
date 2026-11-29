/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.7: Matrix Operations
 * Description: This program accepts a 3x3 matrix
 * and calculates the sum of each row, each column
 * and the main diagonal.
 */
package Laboratory8;

import java.util.Scanner;

public class MatrixOperations {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        System.out.println("Enter 9 numbers for the 3x3 matrix:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Enter value for row " + (i + 1)
                        + ", column " + (j + 1) + ": ");

                matrix[i][j] = input.nextInt();
            }
        }

        System.out.println("\nMatrix:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }

        // Sum of rows
        System.out.println("\nRow sums:");

        for (int i = 0; i < 3; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += matrix[i][j];
            }

            System.out.println("Row " + (i + 1) + ": " + sum);
        }

        // Sum of columns
        System.out.println("\nColumn sums:");

        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += matrix[i][j];
            }

            System.out.println("Column " + (j + 1) + ": " + sum);
        }

        // Main diagonal
        int diagonalSum = 0;

        for (int i = 0; i < 3; i++) {
            diagonalSum += matrix[i][i];
        }

        System.out.println("\nMain diagonal sum: " + diagonalSum);

        input.close();
    }
}