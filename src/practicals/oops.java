package practicals;
//Program to demonstrate the use of inheritance and polymorphism. 

import java.util.Scanner;

class Animal{
   String name;

   Animal(String name){
      this.name = name;
   }

   //method to be overridden
   void sound(){
      System.out.println(name + " makes a sound.");
   }
}

//Child class
class Cat extends Animal{
   Cat(String name){
      super(name);
   }

   //Method overridding
   @Override void sound(){
      System.out.println(name + " Meowsss~.");
   }
}

class Dog extends Animal{
   Dog(String name){
      super(name);
   }

   @Override
   void sound(){
      System.out.println(name + " Barks~.");
   }
}

public class oops {
   public static void main(String args[]){

      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the name of the Cat : ");
      String catname = sc.nextLine();

      System.out.println("Enter the name of Dog : ");
      String dogname = sc.nextLine();

      Cat cat = new Cat(catname);
      Dog dog = new Dog(dogname);

      //Inheritance
      System.out.println("\nInheritance :-");
      cat.sound();
      dog.sound();

      System.out.println("\nPolymorphism :-");
      Animal animal;
      animal = dog;
      animal.sound();

      animal = cat;
      animal.sound();

      sc.close();
   }
   
}
