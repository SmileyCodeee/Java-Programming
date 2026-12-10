// Java Abstract class
package src.oops;

abstract class Parent{
   public void Hair(){
      System.out.println("Hair is brown");
   }

   abstract public void greet();
   abstract public void greet2();
}

class Child extends Parent{
   
   @Override 
   public void greet(){
      System.out.println("I am 1st child");
   }

   @Override 
   public void greet2(){
      System.out.println("Good Morning!!!!");
   }
}

class Child2 extends Parent{
   @Override 
   public void greet(){
      System.out.println("I am 2nd child.");
   }

   @Override 
   public void greet2(){
      System.out.println("Good Afternoon!!");
   }
}

public class AbstractClass {
   public static void main(String [] args){

      Child ch = new Child();
      Child2 ch2 = new Child2();

      ch.Hair();
      ch.greet();
      ch.greet2();

      System.out.println();

      ch2.Hair();
      ch2.greet();
      ch2.greet2();

   }
}
