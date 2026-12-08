package Assignment.A01_If_else.A01Fundamentals;

/*
Determine whether a character is uppercase, lowercase, digit or special character.
 */

import java.util.Scanner;

public class CharacterClassification {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char character = sc.next().charAt(0);

        System.out.println("Your character is " + character);

        if (Character.isUpperCase(character)) {
            System.out.println("Character is uppercase");
        }
        else if (Character.isLowerCase(character)) {
            System.out.println("Character is lowercase");
        }
        else if (Character.isDigit(character)) {
            System.out.println("Character is a digit");
        }
        else {
            System.out.println("Character is a special character");
        }

        sc.close();
    }
}
