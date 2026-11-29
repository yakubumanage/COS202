/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 6
 * Task 6.6: Student Class List
 * Description: This program stores information for
 * ten students, calculates their average score and
 * identifies the student with the highest score.
 */
package Laboratory6;

public class ClassList {

    public static void main(String[] args) {

        Student[] students = new Student[10];

        students[0] = new Student("John", 101, 85);
        students[1] = new Student("Mary", 102, 90);
        students[2] = new Student("Peter", 103, 75);
        students[3] = new Student("Grace", 104, 88);
        students[4] = new Student("David", 105, 92);
        students[5] = new Student("James", 106, 70);
        students[6] = new Student("Sarah", 107, 95);
        students[7] = new Student("Paul", 108, 80);
        students[8] = new Student("Ruth", 109, 78);
        students[9] = new Student("Daniel", 110, 89);

        double sum = 0;

        Student highest = students[0];

        System.out.println("CLASS LIST");

        for (int i = 0; i < students.length; i++) {

            System.out.println(students[i]);

            sum += students[i].getScore();

            if (students[i].getScore() > highest.getScore()) {
                highest = students[i];
            }
        }

        double average = sum / students.length;

        System.out.println("\nStudent with the highest score:");
        System.out.println(highest);

        System.out.println("\nClass Average: " + average);

    }
}