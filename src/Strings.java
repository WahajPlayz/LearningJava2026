import java.util.Scanner;

public class Strings {
    public static void main(String[] args){
        /* STRING & STRING METHODS */

        String name = "WahajPlayz";
        String occupation = "YouTube";
        occupation += "r";

        System.out.println("My name is " + name + " and I am a " + occupation);

        String sentence = "Hello, how are you doing? Hello";
        System.out.println(sentence);

        // Upper Case & Lower Case
        System.out.println("Lower Case: " + sentence.toLowerCase());
        System.out.println("Upper Case: " + sentence.toUpperCase());

        // Contain
        System.out.println("Does it contain \"hello\": " + sentence.contains("hello")); // Contain Metored is Case sensisitive

        // Replacing
        System.out.println(sentence.replace("Hello", "Howdy, Howdy"));
        // Replace methord is to replace a word

        // charAt --> Programmers start count at 0
        System.out.println(sentence.charAt(8));

        // Sentence is not modified!
        System.out.println(sentence);

        System.out.println("---------------");

        // Think back String Comparisons!
        System.out.println("What is your name?");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.next();

        if(input == "WahajPlayz") {
            System.out.println("Yep, it's WahajPlayz with ==");
        } else {
            System.out.println("Nope, it's not WahajPlayz with ==");
        }

        if(input.equals("WahajPlayz")) {
            System.out.println("Yep, it's WahajPlayz with equals");
        } else {
            System.out.println("Nope, it's not WahajPlayz with equals");
        }

        System.out.println("---------------");

        /* Note on Scanners and Strings! */
        System.out.println("What is your Full Name?");
        input = scanner.next(); // Using Next will not work!

        if(input == "WahajPlayz_Dev") { // You name is Joe Kaupenjoe? L O L!
            System.out.println("Yep, it's WahajPlayz_Dev with ==");
        } else {
            System.out.println("Nope, it's not WahajPlayz_Dev with ==");
        }

        if(input.equals("WahajPlayz_Dev")) {
            System.out.println("Yep, it's WahajPlayz_Dev with equals");
        } else {
            System.out.println("Nope, it's not WahajPlayz_Dev with equals");
        }

        // This doesn't work, because scanner.next() "stops" reading when it sees a space character!
        // We need to use scanner.nextLine(), BUT in order to do this,
        // the remaining input must be "cleared" by calling scanner.nextLine() again!
        System.out.println("---------------");
        scanner.nextLine();

        System.out.println("What is your Full Name?");
        input = scanner.nextLine(); // Using Next will not work!

        if(input == "WahajPlayz_Dev") {
            System.out.println("Yep, it's WahajPlayz_Dev with ==");
        } else {
            System.out.println("Nope, it's not WahajPlayz_Dev with ==");
        }

        if(input.equals("WahajPlayz_Dev")) {
            System.out.println("Yep, it's WahajPlayz_Dev with equals");
        } else {
            System.out.println("Nope, it's not WahajPlayz_Dev with equals");
        }
    }
}
