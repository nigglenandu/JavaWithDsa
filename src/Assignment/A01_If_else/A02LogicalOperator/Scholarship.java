
package Assignment.A01_If_else.A02LogicalOperator;

/*
Award scholarship if marks are at least 85
and attendance is at least 80%.
*/

import java.util.Scanner;

public class Scholarship {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        float marks = sc.nextFloat();

        System.out.print("Enter your attendance percentage: ");
        float attendance = sc.nextFloat();

        if (marks >= 85 && attendance >= 80) {
            System.out.println("Congratulations! You are eligible for a scholarship.");
        } else {
            System.out.println("Sorry! You are not eligible for a scholarship.");
        }

        sc.close();
    }
}
