package src.oops;
import java.util.Scanner;

class Book{
   String name;
   float price;

   public Book(String name, float price){
      this.name = name;
      this.price = price;
   }

   public void display(){
      System.out.println("Name of the book : " + name);
      System.out.println("Price : " + price);
   }
}

public class Constructor {
   public static void main(String [] args){
      Scanner sc = new Scanner(System.in);

      // Creating 3 objects
    System.out.print("Enter the name of the first book: ");
    String n1 = sc.nextLine();

    System.out.print("Enter the price: ");
    float p1 = sc.nextFloat();
    sc.nextLine();

    System.out.print("Enter the name of the second book: ");
    String n2 = sc.nextLine();

    System.out.print("Enter the price: ");
    float p2 = sc.nextFloat();
    sc.nextLine();

    System.out.print("Enter the name of the third book: ");
    String n3 = sc.nextLine();

    System.out.print("Enter the price: ");
    float p3 = sc.nextFloat();

    Book b1 = new Book(n1, p1);
    Book b2 = new Book(n2, p2);
    Book b3 = new Book(n3, p3);

    System.out.println("\n--- Book Details ---");

    b1.display();
    b2.display();
    b3.display();

    // Making 2 objects eligible for garbage collection
    b2 = null;
    b3= null;

    System.out.println("\nFirst and second book objects are now eligible for garbage collection.");

    System.out.println("\n--- Remaining Book ---");
    b1.display();

    sc.close();
   }
}
