/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 2
 * Task 2.1: Temperature Conversion
 * Description: This program converts a temperature
 * from Celsius to Fahrenheit using the conversion formula.
 * It also demonstrates the difference between integer
 * division and floating-point division in Java.
 */
public class Temperature {
    public static void main(String[] args) {
        double celsius = 36.6;
        double fahrenheit = celsius * 9.0 / 5 + 32;
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit);
    }
}
