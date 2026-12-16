package exceptionHandling;

public class try_catch {
   public static void main(String [] args){
      int n = 20, num = 0;

      try{
         int res = n / num;
         System.out.println("Result : " + res);
      }
      catch (ArithmeticException e){
         System.out .println("Error: Division by 0");
      }
      
      System.out.println("Program continues... ");
   }
}
