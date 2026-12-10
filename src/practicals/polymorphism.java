package practicals;
import java.util.Scanner;

class Vehicle{
   String name;

   Vehicle(String name){
      this.name = name;
   } 
   void sound(){
      System.out.println(name + " makes a sound.");
   }  
}

class Car extends Vehicle{

   Car(String name){
      super(name);
   }

   @Override void sound(){
      System.out.println(name + " Stuuuu~");
   }
}

class Bike extends Vehicle{
   Bike(String name){
      super(name);
   }

   @Override void sound(){
      System.out.println(name + " Roarrrrrr~.");
   }
}

public class polymorphism {
   public static void main(String[] args){
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter the model of the Car : ");
      String carname = sc.nextLine();

      System.out.print("Enter the model of the Bike : ");
      String bikename = sc.nextLine();

      Car car = new Car(carname);
      Bike bike = new Bike(bikename);

      System.out.println("\nPolymorphism :- ");
      Vehicle vehicle;
      vehicle = car;
      vehicle.sound();
      vehicle = bike;
      vehicle.sound();

      sc.close();
   }
}
