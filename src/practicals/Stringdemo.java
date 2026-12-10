package practicals;
import java.util.Scanner;

public class Stringdemo {
   public static void main(String[] args){
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter a string : ");
      String str = sc.nextLine();


      System.out.println("\n------------- String Operators -------------\n");
      
       // Length
        System.out.println("Length: " + str.length());

        // Character at a position
        System.out.println("Second character: " + str.charAt(1));

        // Convert to uppercase
        System.out.println("Uppercase: " + str.toUpperCase());

        // Convert to lowercase
        System.out.println("Lowercase: " + str.toLowerCase());

        // Concatenation
        System.out.print("Enter another string: ");
        String str2 = sc.nextLine();

        System.out.println("Concatenated String: " + str.concat(str2));

        // Comparison
        System.out.println("Are strings equal? " + str.equals(str2));

        // Searching
        System.out.print("Enter text to search: ");
        String search = sc.nextLine();

        System.out.println("Position: " + str.indexOf(search));

        // Substring
        if (str.length() >= 4) {
            System.out.println("First 4 characters: " + str.substring(0, 4));
        }

        // Replace
        System.out.print("Enter text to replace: ");
        String oldText = sc.nextLine();

        System.out.print("Enter new text: ");
        String newText = sc.nextLine();

        System.out.println("After replacement: "
                + str.replace(oldText, newText));

        sc.close();

   }
}
