/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 4
 * Task 4.7: Days in a Month
 * Description: This program accepts a year and
 * month number, then determines the number of days
 * in that month. It also checks leap years to
 * determine whether February has 28 or 29 days.
 */
import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = input.nextInt();

        System.out.print("Enter month number (1-12): ");
        int month = input.nextInt();

        int days = 0;

        if (year <= 0 || month < 1 || month > 12) {
            System.out.println("Invalid year or month");
        } else {
            switch (month) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    days = 31;
                    break;

                case 4:
                case 6:
                case 9:
                case 11:
                    days = 30;
                    break;

                case 2:
                    if (year % 400 == 0 ||
                        (year % 4 == 0 && year % 100 != 0)) {
                        days = 29;
                    } else {
                        days = 28;
                    }
                    break;
            }

            System.out.println("Number of days: " + days);
        }

        input.close();
    }
}