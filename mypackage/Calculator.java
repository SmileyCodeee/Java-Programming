package mypackage;
import java.util.Scanner;

public class Calculator {

   public void add(int a, int b){
      System.out.println("\nAddition : " + (a + b));

   }

   public void sub(int a, int b){
      System.out.println("\nSubstraction : " + ( a - b

      ));
   }

   public void multi(int a, int b){
      System.out.println("\nMultiplication : " + (a * b));
   }

   public void divi(int a, int b){
      System.out.println("\nDivision of " + a + " / " + b + " = " + (a/b));
   }

   public void mod(int a, int b){
      System.out.println("\nModulus of " + a + " % " + b + " = " + (a%b));
   }
}
