/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.8: Student and Course Marks
 * Description: This program stores marks for five
 * students across four courses and calculates
 * individual student totals, averages and course averages.
 */
package Laboratory8;

public class StudentCourseMarks {

    public static void main(String[] args) {

        int[][] marks = {
            {80, 75, 90, 85},
            {70, 65, 80, 75},
            {90, 85, 95, 80},
            {60, 70, 75, 65},
            {85, 90, 80, 95}
        };

        System.out.println("STUDENT TOTALS AND AVERAGES");

        for (int i = 0; i < 5; i++) {

            int total = 0;

            for (int j = 0; j < 4; j++) {
                total += marks[i][j];
            }

            double average = total / 4.0;

            System.out.println("Student " + (i + 1));

            System.out.println("Total: " + total);

            System.out.println("Average: " + average);

            System.out.println();
        }

        System.out.println("COURSE AVERAGES");

        for (int j = 0; j < 4; j++) {

            int total = 0;

            for (int i = 0; i < 5; i++) {
                total += marks[i][j];
            }

            double average = total / 5.0;

            System.out.println("Course " + (j + 1)
                    + " Average: " + average);
        }
    }
}