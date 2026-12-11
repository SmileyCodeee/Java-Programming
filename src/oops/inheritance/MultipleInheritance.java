package oops.inheritance;

import java.util.Scanner;

// Base Class
class Base {
    String n;
    int a;

    Base(String name, int age) {
        this.n = name;
        this.a = age;
    }

    void display() {
        System.out.println("Hello!!! I am Base class.");
        System.out.println("First Name: " + n);
        System.out.println("Age: " + a);
    }
}

// First Interface
interface LastName {
    void setLastName(String name);
}

// Second Interface
interface Batch {
    void setBatchNo(int num);
}

// Single Inheritance
class Derived extends Base {

    Derived() {
        super("Michael", 22);
    }

    @Override
    void display() {
        System.out.println("Hello!!! I am Derived class.");
        System.out.println("First Name: " + n);
        System.out.println("Age: " + a);
    }

    void show() {
        System.out.println("I inherit from the Base class.");
    }
}

// Multiple Inheritance through Interfaces
class Derived2 extends Base implements LastName, Batch {

    String lname;
    int bno;

    Derived2(String name, int age) {
        super(name, age);
    }

    @Override
    public void setLastName(String name) {
        this.lname = name;
    }

    @Override
    public void setBatchNo(int num) {
        this.bno = num;
    }

    @Override
    void display() {
        System.out.println("Hello!!! I am Derived2 class.");
        System.out.println("Full Name: " + n + " " + lname);
        System.out.println("Age: " + a);
        System.out.println("Batch Number: " + bno);
    }
}

// Main Class
public class MultipleInheritance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Base Class Object
        System.out.print("Enter first name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        Base b = new Base(name, age);

        System.out.println("\n--- Base Class ---");
        b.display();

        // Multiple Inheritance through Interfaces
        System.out.println("\n--- Multiple Inheritance ---");
        System.out.print("Enter last name: ");
        String lname = sc.nextLine();

        System.out.print("Enter batch number: ");
        int no = sc.nextInt();

        Derived2 d2 = new Derived2("Lily", 25);

        d2.setLastName(lname);
        d2.setBatchNo(no);

        System.out.println();
        d2.display();

        sc.close();
    }
}