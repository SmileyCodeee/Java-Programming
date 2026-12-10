package src.basic;


/*
   Program to find if an integer is Even or Odd.
   Solution : if it is divisible by 2 and its reminder is 0, then it is even or else odd.

   For example : 22 divided by 2 is 11, 22 is even.
*/

import java.util.Scanner;

public class EvenorOdd{
   public static void main (String [] args){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number : ");
      int num = sc.nextInt();

         if(num % 2 == 0)
            System.out.println(num + " is an Even integer.");
         else if(num < 0)
            System.out.println("Integer must be positive.");
         else
            System.out.println(num + " is a Odd integer.");

      sc.close();
   }
}
   