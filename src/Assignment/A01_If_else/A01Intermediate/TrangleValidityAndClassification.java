
package Assignment.A01_If_else.A01Intermediate;

import java.util.Scanner;

public class TrangleValidityAndClassification {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();

        if (a + b > c && b + c > a && a + c > b
                && a > 0 && b > 0 && c > 0) {

            System.out.println("Its valid triangle");

            if (a == b && b == c) {
                System.out.println("Equilateral");
            }
            else if (a == b || b == c || c == a) {
                System.out.println("Isosceles");
            }
            else {
                System.out.println("Scalene");
            }

        }
        else {
            System.out.println("Invalid Triangle");
        }

        sc.close();
    }
}
