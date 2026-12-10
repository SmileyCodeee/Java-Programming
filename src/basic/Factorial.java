/*
Java Program to find the Factorial of given number.
For example : n = 6     1*2*3*4*5*6 = 720
*/

package src.basic;
import java.util.Scanner;

public class Factorial {
   public static void main(String [] args){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number : ");
      int n = sc.nextInt();
      int fact = 1;

      for(int i = 1; i<=n; i++)
         fact = fact * i;

      System.out.println("\nFactorial : " + fact);
      sc.close();

   }
   
}
