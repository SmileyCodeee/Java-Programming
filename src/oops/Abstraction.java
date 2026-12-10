/* Porogram to use abstarct and interface 
Here i created an abstract class called Vehicle.
And an interface called Bike.

An interface binds related methods and properties which must be fulfilled by the classes implementing it.
*/

package src.oops;

import java.util.Scanner;

abstract class Vehicle{
   abstract void start(int n);  //Abstract method
   
   void stop(){      //concrete method
      System.out.println("Vehicle stopped. Abstract Concrete method");
   }
}

class Car extends Vehicle{
   @Override void start(int n){     //overridding abstract method
      for(int i = 0; i < n; i++)
         System.out.print("Broom\t");
      System.out.println("Abstract method");
      System.out.println();
   }
}

interface Bike{
   int increment = 1;
   int decrement = 1;
   void applybrake(int decrement);
   void speedup(int increment);
}

class Yamaha implements Bike{

   public void applybrake(int decrement){
      System.out.println("Bike stopped.");
      decrement--;
   }

   public void speedup(int increment){
      System.out.println("Bike started.");
      increment++;
   }

   void blowHorn(){
      System.out.println("Pee pee pee.");
   }
}

public class Abstraction {
   public static void main(String [] args){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a num : ");
      int n = sc.nextInt(); 

      Vehicle v = new Car();
      v.start(n);
      System.out.println();
      v.stop();

      Yamaha y = new Yamaha();

      System.out.println();
      y.applybrake(n);
      System.out.println();
      y.speedup(n);

      sc.close();
   }
   
}
