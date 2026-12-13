import java.util.Scanner;

public class AdvanceCalulator{
    public static void main(String[] args){
        System.out.println("Calulator Type in / Addition = + / Subtraction = - / Multiplying = * / Dividing = \"/\"");


        Scanner scanner = new Scanner(System.in);
        String Variable = scanner.nextLine();
        if (Variable.equals("+")){
            System.out.println("Enter an integer to add on to the other Interger : First Interger you are typing in right now");
            int Number1 = scanner.nextInt();
            System.out.println("Enter the second Interger please");
            int Number2 = scanner.nextInt();
            int Equal = Number1 + Number2;

            System.out.println("The Answer is: " + Equal);
        }
        else if(Variable.equals("-")){
            System.out.println("Enter a Interger to Subtract on to the other Interger : First Interger you are typing in right now");
            int Number1 = scanner.nextInt();
            System.out.println("Enter the Second Interger please");
            int Number2 = scanner.nextInt();
            int Equal = Number1 - Number2;

            System.out.println("The Answer is " + Equal);
        } else if(Variable.equals("*")){
            System.out.println("Enter an Interger to Multiply on to the other Interger : First Interger you are typing in right now");
            int Number1 = scanner.nextInt();
            System.out.println("Enter the Second Interger please");
            int Number2 = scanner.nextInt();
            int Equal = Number1 * Number2;
            System.out.println("The Answer is: " + Equal);
        } else if (Variable.equals("/")){
            System.out.println("Enter a Interger to Divide on to the other Interger : First Interger you are typing in right now");
            int Number1 = scanner.nextInt();
            System.out.println("Enter the Second Interger please");
            int Number2 = scanner.nextInt();
            int Equal = Number1 / Number2;
            System.out.println("The Answer is: " + Equal);
        }
        else{
            System.out.println("Error, Invalid Input");
        }
    }
}
