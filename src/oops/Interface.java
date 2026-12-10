package src.oops;
import java.util.Scanner;

interface Bicycle{
   int applyBrake(int decrement, int speed);
   int speedUp(int increment, int speed);

   void name(String n);
}

class Cycle implements Bicycle{
   
   public int applyBrake(int decrement, int speed){
      speed = speed - decrement;
      System.out.println("After decrementing, speed: " + speed + " km/h");
      return speed;
   } 

   public int speedUp(int increment, int speed){
      speed = increment + speed;
      System.out.println("After incrementing, speed: " + speed + " km/h");
      return speed;
   }

   public void name(String n){
      System.out.println("Name of the Cycle : " + n);
   }
}

public class Interface {
   public static void main(String [] args){
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter the name of Bicycle: ");
      String n = sc.nextLine();

      System.out.print("Enter the speed: ");
      int s = sc.nextInt();
      System.out.print("Enter how much to decrement: ");
      int d = sc.nextInt();

      Cycle c = new Cycle();

      s = c.applyBrake(d, s);

      System.out.print("Enter how much to increment: ");
      int i = sc.nextInt();

      c.speedUp(i, s);

      c.name(n);

      sc.close();
   }
}
