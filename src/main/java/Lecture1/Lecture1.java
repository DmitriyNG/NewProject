package Lecture1;

import java.sql.SQLOutput;

public class Lecture1 {

    public static  String classMessage = "Some class message";
    public static void main(String[] args) {
        //Example1
        printHelloWorld();

        //Example2
        printMessage(classMessage);
        printMessage("Qwerty");

        //Example3
        classMessage = "New" + classMessage + "!!!";
        printMessage(classMessage);

        int result = calculateSqrt(5);
        System.out.println(result);

    }
    public static void printHelloWorld() {
        System.out.println("Hello World");
    }
    public static void printMessage(String message) {
        System.out.println(message);
    }
    public static int calculateSqrt(int x) {
        return x * x;
    }
}
