/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 6
 * Task 6.2 and 6.5: Student Class and Object Counting
 * Description: This program creates Student objects,
 * stores student information, displays student details
 * using toString(), and counts the number of objects created.
 */
package Laboratory6;

public class Student {

    private String name;
    private int id;
    private double score;

    // Static counter
    private static int count = 0;

    // Constructor
    public Student(String name, int id, double score) {
        this.name = name;
        this.id = id;
        setScore(score);
        count++;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getScore() {
        return score;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setScore(double score) {
        if (score >= 0) {
            this.score = score;
        } else {
            System.out.println("Invalid score!");
        }
    }

    // Return number of students created
    public static int getCount() {
        return count;
    }

    // toString method
    public String toString() {
        return "Student ID: " + id +
               ", Name: " + name +
               ", Score: " + score;
    }

    // Main method
    public static void main(String[] args) {

        Student student1 = new Student("John", 101, 85);
        Student student2 = new Student("Mary", 102, 90);
        Student student3 = new Student("Peter", 103, 75);
        Student student4 = new Student("Grace", 104, 88);
        Student student5 = new Student("David", 105, 92);

        System.out.println("STUDENT RECORDS");

        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);
        System.out.println(student4);
        System.out.println(student5);

        System.out.println("\nTotal students created: " + Student.getCount());
    }
}