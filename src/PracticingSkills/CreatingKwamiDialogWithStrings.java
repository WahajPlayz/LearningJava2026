package PracticingSkills;

import java.util.Scanner;

public class CreatingKwamiDialogWithStrings {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Creating Kwami Dialog With Strings");

        System.out.println("What is your name?");
        String name = scanner.nextLine();
        String Sentance = "Hello My name is Tikki and I am the kwami Of creation! Nice to meet you ";
        System.out.println(Sentance + name);
    }
}
