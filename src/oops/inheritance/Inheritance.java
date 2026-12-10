//Single inheritance

package src.oops.inheritance;

class Base{
   int x;

   public void setx(int x){
      System.out.println("I am in base and setting X now.");
      this.x = x;
   }

   public void printx(){
      System.out.println("X : " + x);
   }
}

class Derived extends Base{
   int y;

   public int gety(){
      return y;
   }

   public void sety(int y){
      System.out.println("I am in Derived and setting Y now.");
      this.y = y;
   }

   public void printY(){
      System.out.println("Y : " + y);
   }
}

public class Inheritance {
   public static void main(String [] args){
      Base b = new Base();
      b.setx(6);
      b.printx();
      System.out.println();

      Derived d = new Derived();
      d.sety(8);
      d.printY();

   }
}
