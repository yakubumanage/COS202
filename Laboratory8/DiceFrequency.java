/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.6: Dice Throw Frequency
 * Description: This program simulates 60 dice throws
 * and uses an array to count how many times
 * each number from 1 to 6 appears.
 */
package Laboratory8;

import java.util.Random;

public class DiceFrequency {

    public static void main(String[] args) {

        Random random = new Random();

        int[] frequency = new int[7];

        for (int i = 0; i < 60; i++) {

            int dice = random.nextInt(6) + 1;

            frequency[dice]++;
        }

        System.out.println("Dice throwing results:");

        for (int i = 1; i <= 6; i++) {

            System.out.println("Face " + i + ": " + frequency[i] + " times");
        }
    }
}