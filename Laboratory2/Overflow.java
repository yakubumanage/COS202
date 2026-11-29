/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 2
 * Task 2.5: Integer Overflow
 * Description: This program demonstrates integer overflow
 * by adding one to Integer.MAX_VALUE. It also uses
 * the long data type to demonstrate the difference
 * in how larger numerical values are handled.
 */
public class Overflow {
    public static void main(String[] args) {
        int result = Integer.MAX_VALUE + 1;
        System.out.println("Integer result: " + result);
        long longResult = (long) Integer.MAX_VALUE + 1;
        System.out.println("Long result: " + longResult); 
    }
}
