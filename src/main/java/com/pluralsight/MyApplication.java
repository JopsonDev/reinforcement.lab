package com.pluralsight;

import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) {
        //step 3
        Scanner myScanner = new Scanner(System.in);
        System.out.println("-----------------------------------------------------------");
        /*System.out.print("Name: ");
        String name = myScanner.nextLine(); */
        String name = getName(myScanner);
        System.out.println("-----------------------------------------------------------");
        /* System.out.print("Age: ");
        int age = myScanner.nextInt(); */
        int age = getAge(myScanner);
        System.out.println("-----------------------------------------------------------");
       /* System.out.println(name);
        System.out.println(age*);*/
        checkName(name); //step 7
        System.out.println("-----------------------------------------------------------");

        //step 4
        if (age >= 18) {
            System.out.println("Old enough to vote");
        } else {
            System.out.println("Not old enough to vote");
        }
        System.out.println("-----------------------------------------------------------");
        //step 12
        String notWelcome = (name.equalsIgnoreCase("Lara") ? "Not Welcome" : "WELCOME");
        System.out.println(notWelcome);
        System.out.println("-----------------------------------------------------------");

        message(name, age); //part of step 5
        System.out.println("-----------------------------------------------------------");
        drinking(name, age); //part of 8
        System.out.println("-----------------------------------------------------------");
        sqRoot(25); //doesnt say print or get user input part 9
        //System.out.println("-----------------------------------------------------------");
        greater(10, 6); //step 11
        System.out.println("-----------------------------------------------------------");
        //part of step 13
        int large = larger(25, 600);
        System.out.println(large);
        System.out.println("-----------------------------------------------------------");
        random();//step 14
        System.out.println("-----------------------------------------------------------");
        //step 15
        int small = smaller(55, 423923);
        System.out.println(small);
        System.out.println("-----------------------------------------------------------");

        //step 6
    }

    //step 5
    public static void message(String name, int age) {
        System.out.println("Well " + name + " you are " + age + " years old!");
    }
    //step 6
    public static String getName(Scanner newScanner) {
        System.out.print("Name: ");
        String name = newScanner.nextLine();
        System.out.println("Name: " + name);
        return name;
    }
    //step 6
    public static int getAge(Scanner ageScanner) {
        System.out.print("Age: ");
        int age = ageScanner.nextInt();
        System.out.println("Age: " + age);
        return age;
    }
    //step 7 + step 10
    public static void checkName(String name) {
/*      String isName = (name.equalsIgnoreCase("Alice")) ? "Welcome Alice!" : "Welcome!";
        System.out.println(isName); original part 7*/
        switch (name.toLowerCase()){
            case "alice" -> System.out.println("Welcome Alice!");
            case "bob" -> System.out.println("Want to grab a drink?");
            default -> System.out.println("Welcome!");
        }
        }
    //step 8
    public static void drinking(String name, int age) {
        if (name.equalsIgnoreCase("bob") && age >= 21) {
            System.out.println("You are old enough to drink");
        } else {
            System.out.println("You are not old enough to drink");
        }
    }
    //step 9
    public static double sqRoot(double number) {
        return Math.sqrt(number);
    }
    //step 11
    public static void greater(int x, int y) {
        boolean great = x > y;
        System.out.println(great);
    }
    // step 13
    public static int larger(int x, int y){
        return Math.max(x, y);
    }
    // step 14
    public static void random(){
        System.out.println((int)(Math.random() * 10) + 1);
    }
    //step 15
    public static int smaller(int x, int y) {
        return Math.min(x, y);
    }
}


