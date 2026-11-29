/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 3
 * Task 3.5 and 3.7: File Totals and File Error Handling
 * Description: This program reads ten integers from
 * scores.txt and calculates their sum, largest value
 * and average. It also handles missing files by
 * displaying a friendly error message.
 */
package Laboratory3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileTotals {
    public static void main(String[] args) {
        int sum = 0;
        int largest = Integer.MIN_VALUE;
        int count = 0;
        File file = new File("scores.txt");
        try {
            Scanner input = new Scanner(file);
            while (input.hasNextInt()) {
                int number = input.nextInt();

                sum += number;
                count++;

                if (number > largest) {
                    largest = number;
                }
            }

            input.close();

            System.out.println("Sum: " + sum);
            System.out.println("Largest: " + largest);

            if (count > 0) {
                System.out.println("Average: " + (double) sum / count);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}