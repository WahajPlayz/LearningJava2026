import java.util.Scanner;

public class Boolean {
    public static void main(String [] args){
        /* BOOLEANS & LOGIC */

        // Booleans are either true or false
        boolean HaveTheWillToTestBeta = true;
        boolean LoveMineraculous = true;
        System.out.println("THIS IS A AMAZING MOD " + LoveMineraculous + "Do You have the will power to test it? " + HaveTheWillToTestBeta);

        boolean isCreative = false;
        System.out.println("Player is in Creative Mode: " + isCreative);


        /* COMPARISON (< <= >= > == !=) */
        int points = 69;
        int pointsForPassing = 55;
        boolean hasPassedTest = points >= pointsForPassing;
        System.out.println("Has passed Test: " + hasPassedTest);

        int health = 0;
        boolean isAlive = health > 0; // Health = 1 TRUE, Health = 0 False
        System.out.println("Is Player still alive? " + isAlive);

        // (VARIABLE/VALUE comp VARIABLE/VALUE) ==> BOOLEAN
        // int + int ==> int

        // BEWARE of STRINGS
        Scanner scanner = new Scanner(System.in);
        String name = scanner.next();
        boolean isWahajPlayz = name.equals("WahajPlayz"); // .equals for Strings

        System.out.println("Is Your Name WahajPlayz? " + isWahajPlayz);


        /* LOGIC */
        // "addition" and "subtraction" for Booleans
        // (BOOLEAN logic BOOLEAN) ==> BOOLEAN

        // OR || ==> (a || b)
        // a | b | c
        // 0 | 0 | 0
        // 1 | 0 | 1
        // 0 | 1 | 1
        // 1 | 1 | 1

        // AND && ==> (a && b)
        // a | b | c
        // 0 | 0 | 0
        // 1 | 0 | 0
        // 0 | 1 | 0
        // 1 | 1 | 1

        // NOT !
        // a | !a
        // 0 |  1
        // 1 |  0

        boolean passedTest1 = true;
        boolean passedTest2 = true;
        boolean hasgraduated = passedTest1 && passedTest2;

        System.out.println("have you passed? " + hasgraduated);

        // Mining Example
        boolean hasPickaxe = true;
        int durability = 5;
        int neededDurability = 9;

        boolean canMine3x3Area = (hasPickaxe && (durability >= neededDurability)) || isCreative;

        System.out.println("can you mine this 3x3 diamond area: " + canMine3x3Area);


        /* DRINKING AGE EXAMPLE */
        System.out.println("What is your age?");
        int age = scanner.nextInt();
        System.out.println("Put in true or false, are you from Europe?");
        boolean isEuropean = scanner.nextBoolean();

        int euDrinkingAge = 18;
        int usDrinkingAge = 21;

        boolean isAmerican = !isEuropean;
        boolean couldDrinkInEU = age >= euDrinkingAge;
        boolean couldDrinkInUS = age >= usDrinkingAge;

        boolean canPersonDrinkAlcohol = isEuropean && couldDrinkInEU || isAmerican && couldDrinkInUS;
        System.out.println("Can you drink? " + canPersonDrinkAlcohol);

        // Practising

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
