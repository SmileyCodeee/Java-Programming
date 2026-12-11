//Hierarchical = one base, multiple derived

package oops.inheritance;

class Person {
   private String n;
   private int a;

   public Person(String name, int age){
      this.n = name;
      this.a = age;
   }

   public void display(){
      System.out.println("Name : " + this.n + "\tAge : " + this.a);
   }

   public String getName() {
        return this.n;
    }
    public int getAge () {
        return this.a;
    }
}

class Employee extends Person {
   private String roll;
   private int s;

   public Employee(String name, int age, String RollNo, int salary){
      super(name, age);
      this.roll = RollNo;
      this.s = salary;
   }

   public void display(){
      System.out.println("Name : " + this.getName() + "\tAge : " + this.getAge());
      System.out.println("Roll No : " + this.roll + "\tSalary ; " + this.s);
   }
}

class Employee2 extends Person{
   private String dept, phoneNo;

   public Employee2(String name, int age, String rollNo, String dept, String phoneNo){
      super(name, age);
      this.dept = dept;
      this.phoneNo = phoneNo;
   }

   public void display(){
      System.out.println("Name : " + this.getName() + "\tAge : " + this.getAge());
   }

   public String getdept(){ return this.dept; }
   public String getphoneNo(){ return this.phoneNo; }
}

public class HierarchicalInheritance {
   public static void main(String [] args){
      Person p = new Person("Ria", 29);
      System.out.println("Base Class :-");
      p.display();

      Employee e = new Employee("Jennie", 28, "AB2001", 600000);
      System.out.println("\nDerived class 1 :-");
      e.display();

      System.out.println("");

      Employee2 e2 = new Employee2("Sweta Devi", 21, "AV2002", "CS", "8476392101");
      System.out.println("\nDerived class 2 :-");
      e2.display();

      System.out.println("Department : " + e2.getdept() + "\t\tPhone No : " + e2.getphoneNo());
      
   }
}
