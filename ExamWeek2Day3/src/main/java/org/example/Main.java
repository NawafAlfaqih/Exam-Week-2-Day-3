package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //Q1
//        System.out.print("Enter num1: ");
//        int num1 = input.nextInt();
//        System.out.print("Enter num2: ");
//        int num2 = input.nextInt();
//        System.out.print("Enter num3: ");
//        int num3 = input.nextInt();
//
//        if(num1 > num2 && num1 > num3)
//            System.out.println("The Largest is: "+num1);
//        else if(num2 > num3)
//            System.out.println("The Largest is: "+num2);
//        else
//            System.out.println("The Largest is: "+num3);

        //Q2
//        System.out.print("input a String: ");
//        String str1 = input.nextLine();
//
//        int lastIndex = str1.length() - 1;
//        int index = 0;
//        do {
//            System.out.print("Enter an index in range (0-" + lastIndex + "): ");
//            index = input.nextInt();
//        } while(!(index > 0 && index <= lastIndex));
//        System.out.println("The Character at index "+index+" is -> '"+str1.charAt(index)+"'");

        //Q3
//        int sum = 0 , num = 0;
//        do {
//            System.out.print("Enter a number to sum or enter (0) to exit: ");
//            num = input.nextInt();
//
//            sum += num;
//        } while(num != 0);
//        System.out.println("The sum = "+ sum);

        //Q4
//        int[] numbers = {10,-21,30,31,-25};
//        for (int n: numbers){
//            if (n > 0)
//                System.out.println(" "+n+" is a positive number");
//            else if(n < 0)
//                System.out.println(n+" is a negative number");
//            else
//                System.out.println("  The number is Zero");
//        }

        //Q5
//        String[] words = {"Tuwaiq", "Bootcamp" , "Student", "JAVA"};
//        String shortest = words[0];
//        for (String w: words){
//            if(w.length() < shortest.length())
//                shortest = w;
//        }
//        System.out.println("The shortest word is: "+ shortest);
    }
}