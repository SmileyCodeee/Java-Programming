/*
Single Inheritance and Hierarchiacl inheritance

Single = base class inherited by one derived class
Hierarchiacl = one base interited by multiple derived class
Multilevel = more than one base class inherited by one derived class
*/

package src.oops.inheritance;
import java.util.Scanner;

class Base{       //Base 1
   void display(){
      System.out.println("Helloooo!!!! I am Base class 1.");
   }
}

class Base2{      //Base 2
   void greet(){
      System.out.println("Helloooo!!!!\nGood morning!!!! I am Base class 2.");
   }
}

class Derived extends Base{      //Derived 1
   @Override
   void display(){
      System.out.println("Helloooo!!!! I am Derived class 1, inheritin Base class 1.");
   }

   String n;
   int a;

   Derived(String name, int age){
      this.n = name;
      this.a = age;
   }

   void show(){
      System.out.println("Name : " + n);
      System.out.println("Age : " + a);
   }
}

class Derived2 extends Base{     //Derived 2
   @Override 
   void display(){
      System.out.println("Helloooo!!!! I am Derived class 2, inheriting Base class 1.");
   }
}

class Derived3 extends Derived{
   Derived3(){    //Explicitly call the parameterized constructor of Derived
      super("Lily", 18);
   }

   void hello(){
      System.out.println("Good morning!! I am Derived class 3, inheriting Base class 2");
   }

   @Override 
   void display(){
      System.out.println("Helloooo!!!! this is Derived class method, inheriting Base class 1 and inherited by Derived class 3.");
   }

   @Override 
   void show(){
      System.out.println("Name : Lily");
      System.out.println("Age : 18");
   }
}

public class Inheritance_Types {
   public static void main(String [] args){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter Name : ");
      String n = sc.nextLine();

      System.out.print("Enter Age : ");
      int a = sc.nextInt();

      Derived d = new Derived(n, a);
      d.display();
      d.show();

      System.out.println();

      Derived2 d2 = new Derived2();
      d2.display();

      System.out.println();

      Derived3 d3 = new Derived3();

      d3.display();
      d3.show();
      d3.hello();

      sc.close();
   }
}
