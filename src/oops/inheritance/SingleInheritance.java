package src.oops.inheritance;

class Person {
    private String name;
    private int age;

    public Person (String name, int age) {
        this.name = name; 
        this.age = age;
    }
    public void display() {
        System.out.println("Name: " + this.name + ", Age = " + this.age);
    }
    public String getName() {
        return this.name;
    }
    public int getAge () {
        return this.age;
    }
}

class Employee extends Person {
    private int employeeId;
    private String department;

    public Employee( String name, int age, int employeeId, String department) {
        super(name, age);
        this.employeeId = employeeId;
        this.department = department;
    }

    public void display() {
        System.out.println("Name: " + this.getName() + 
            ", Age = " + this.getAge());
        System.out.println("Employee ID: "+ this.employeeId +
            ", Department: " + this.department);
    }

    public String getDepartment() { return this.department; }
    public int getEmployeeId() { return this.employeeId; }
}

public class SingleInheritance {
    public static void main(String [] args ) {
        Person p = new Person("Harshita", 21);
        p.display();
        

        Employee e = new Employee("Sweta", 21, 5001, "CS");
        e.display();
        
        Employee e2 = new Employee("Mai", 20, 5002, "HR");
        System.out.println("Employee ID: " + e2.getEmployeeId() + 
            ", Name: "+ e2.getName());
    }
}