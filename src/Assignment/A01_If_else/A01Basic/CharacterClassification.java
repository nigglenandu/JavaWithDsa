package Assignment.A01_If_else.A01Basic;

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

    public static class VotingEligibility {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            System.out.print("Are you a citizen? (true/false): ");
            boolean isCitizen = sc.nextBoolean();

            if (age >= 18 && isCitizen) {
                System.out.println("You are eligible to vote");
            } else {
                System.out.println("You are not eligible to vote");
            }

            sc.close();
        }
    }
}
