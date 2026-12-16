package exceptionHandling;

public class finallyBlock {
   public static void main(String [] args){
       int[] num = {1, 2, 3, 4,};
      try{
         System.out.println(num[6]);
      }
      catch(ArrayIndexOutOfBoundsException e){
         System.out.println("Exception caught.");
      }
      finally{
         System.out.println("Finally Block executed.");
      }
   }
}
