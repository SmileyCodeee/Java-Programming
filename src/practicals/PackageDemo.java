package practicals;

import java.util.Scanner;

import mypackage.Calculator;

public class PackageDemo {
   public static void main(String[] args){
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter first number : ");
      int a = sc.nextInt();

      System.out.print("Enter second number : ");
      int b = sc.nextInt();

      //Creating object of Calculator class
      Calculator cal = new Calculator();

      System.out.println("\n---------- Result ----------\n");

      cal.add(a, b);
      cal.sub(a, b);
      cal.multi(a, b);
      cal.divi(a, b);
      cal.mod(a, b);

      sc.close();
   }
}
