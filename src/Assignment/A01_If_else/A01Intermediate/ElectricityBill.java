
package Assignment.A01_If_else.A01Intermediate;

import java.util.Scanner;

public class ElectricityBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float unit = sc.nextFloat();

        if (unit < 0) {
            System.out.println("Invalid units");
        }
        else if (unit <= 100) {
            System.out.println("Total bill: Rs. " + (unit * 5));
        }
        else if (unit <= 200) {
            System.out.println("Total bill: Rs. "
                    + (100 * 5 + (unit - 100) * 7));
        }
        else {
            System.out.println("Total bill: Rs. "
                    + (100 * 5 + 100 * 7 + (unit - 200) * 10));
        }

        sc.close();
    }
}
