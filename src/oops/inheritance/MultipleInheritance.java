package src.oops.inheritance;

import java.util.Scanner;

class Base {
    String n;
    int a;

    Base(String name, int age) {
        this.n = name;
        this.a = age;
    }

    void display() {
        System.out.println("Hello!!! I am Base class.");
        System.out.println("First Name : " + n);
        System.out.println("Age : " + a);
    }
}

// First Interface
interface lastName {
    void last(String name);
}

// Second Interface
interface batch {
    void batchNo(int num);
}

// Single Inheritance
class Derived extends Base {

   Derived() {
         super("Michael", 22);
   }

   @Override
   void display() {
        System.out.println("First Name : " + n);
        System.out.println("Age : " + a);
   }

   void show() {
      System.out.println("I am Derived Class, inheriting from Base class.");
   }
}

// Multiple Inheritance through Interfaces
class Derived2 extends Base implements lastName, batch {

    String lname;
    int bno;

    Derived2() {
        super("Risha", 25);
    }

    @Override
    public void last(String name) {
        this.lname = name;
    }

    @Override
    public void batchNo(int num) {
        this.bno = num;
    }

    @Override
    void display() {
        System.out.println("Full Name : " + n + " " + lname);
        System.out.println("Age : " + a);
        System.out.println("Batch Number : " + bno);
    }
}

public class MultipleInheritance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name : ");
        String name = sc.nextLine();

        System.out.print("Enter Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        Base b = new Base(name, age);
        b.display();

        System.out.println();

        Derived d = new Derived();
        d.display();
        d.show();

        System.out.println();

        Derived2 d2 = new Derived2();

        System.out.print("Enter Last Name : ");
        String lname = sc.nextLine();

        System.out.print("Batch Number : ");
        int no = sc.nextInt();

        System.out.println();

        d2.last(lname);
        d2.batchNo(no);

        d2.display();

        sc.close();
    }
}