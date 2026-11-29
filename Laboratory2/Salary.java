/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 2
 * Task 2.3: Salary Calculation
 * Description: This program calculates an employee's
 * net salary by subtracting tax and other deductions
 * from the gross salary. It displays the result
 * to two decimal places.
 */
public class Salary {
    public static void main(String[] args) {
        double grossSalary = 250000;
        final double TAX_RATE = 0.10;
        double deduction = 5000;
        double tax = grossSalary * TAX_RATE;
        double netSalary = grossSalary - tax - deduction;
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Tax: " + tax);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Salary: " + String.format("%.2f", netSalary));
    }
}
