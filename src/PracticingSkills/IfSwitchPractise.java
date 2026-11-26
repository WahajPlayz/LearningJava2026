package PracticingSkills;

import java.util.Scanner;

public class IfSwitchPractise {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your will power?");
        int WillPowerLevel = scanner.nextInt();

        if (WillPowerLevel >= 50){
            System.out.println("Are you afraid?");
            String GreenLanternResponse = scanner.nextLine();

            if(GreenLanternResponse.equals("Yes") || GreenLanternResponse.toLowerCase().equals("yes")){
                System.out.println("You are not worthy of the green lantern ring");
            } else if(GreenLanternResponse.equals("No") || GreenLanternResponse.toLowerCase().equals("no")){
                System.out.println("Welcome to sector 2814 you are now responsible of the sector");
            }
        } else {
            System.out.println("You dont have enough will power to get a green lantern ring");
        }


        System.out.println("Are you having a wonderful day?");
        String WonderfulDayResponse = scanner.nextLine();
        if (WonderfulDayResponse.equals("No") || WonderfulDayResponse.toLowerCase().equals("no")){
            System.out.println("One day you will get what you want to get, Think about all the things you have achived!");
        } else if (WonderfulDayResponse.equals("Yes") || WonderfulDayResponse.toLowerCase().equals("yes")){
            System.out.println("Keep on going and have a nice day!");
        }
    }
}
