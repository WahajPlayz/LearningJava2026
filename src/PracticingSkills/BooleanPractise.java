package PracticingSkills;

import java.util.Scanner;

public class BooleanPractise {
    public static void main(String[] args){
        // Practising

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your age?");

        int ageGTA = scanner.nextInt();

        System.out.println("Are you in the EU? Say True or false");

        boolean isInUE = scanner.nextBoolean();

        int euGTAage = 18;
        int usGTAage = 17;



        System.out.println("Is Tommy Adrien? enter true or false?");

        boolean IsTommyConfirmedToBeAdrien = scanner.nextBoolean();

        boolean canPersonGetGTA = (isInUE && ageGTA >= euGTAage) || (!isInUE && ageGTA >= usGTAage);

        System.out.println("Can you get GTA 6: " + canPersonGetGTA);

        // Practising game logics....
        System.out.println("How Much bullets you got to take down 5 robots");

        int bullets = scanner.nextInt();

        boolean canKillRobots = bullets >= 10;

        System.out.println("are you alive? " + canKillRobots);
    }
}
