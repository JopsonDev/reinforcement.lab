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
        String notWelcome = (name.equalsIgnoreCase("Lara") ? "You're Not Welcome" : "WELCOME");
        System.out.println(notWelcome);
        System.out.println("-----------------------------------------------------------");

        message(name, age); //part of step 5
        System.out.println("-----------------------------------------------------------");

        drinking(name, age); //part of 8
        System.out.println("-----------------------------------------------------------");

        double sqnumber = askNumber(myScanner);
        double root = sqRoot(sqnumber); //part 9
        System.out.println("This is the square root: " + root);
        System.out.println("-----------------------------------------------------------");

        greater(myScanner); //step 11
        System.out.println("-----------------------------------------------------------");

        //part of step 13
        double large = larger(5, 77);
        System.out.println("The bigger number is: " + large);
        System.out.println("-----------------------------------------------------------");

        random();//step 14
        System.out.println("-----------------------------------------------------------");

        //step 15
        double small = smaller(22, 45);
        System.out.println("The Smaller number is: " + small);
        System.out.println("-----------------------------------------------------------");
        myScanner.close();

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
    //step 9 scanner
    public static double askNumber(Scanner sqrtScanner){
        System.out.print("What number do you want squared: ");
        return sqrtScanner.nextInt();
    }
    public static double sqRoot(double number) {
        return Math.sqrt(number);
    }
    //step 11
    public static void greater(Scanner greatScanner) {
        System.out.print("First number: ");
        int x = greatScanner.nextInt();
        System.out.print("Second number: ");
        int y = greatScanner.nextInt();
        boolean great = x > y;
        System.out.println("Is the first number greater then the second: " + great);
    }
    // step 13
    public static double larger(double x, double y){
        return Math.max(x, y);
    }
    // step 14
    public static void random(){
        System.out.println("A random number: ");
        int max = 10;
        int min = 1;
        System.out.println((int)(Math.random() * (max - min) + 1 + min));
    }
    //step 15
    public static double smaller(double x, double y) {
        return Math.min(x, y);
    }
}


