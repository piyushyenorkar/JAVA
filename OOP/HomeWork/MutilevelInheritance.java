package OOP.HomeWork;

public class MutilevelInheritance {
    public static void main(String[] args) {
        Person obj;
        obj = new Manager("Piyush");
        obj.display();
        obj = new Employee("Debashree", 75000);
        obj.display();
    }
}
class Person{
    String name;
    String branch;
    Person(String name, String branch){
        this.name = name;
        this.branch = branch;
    }
    void display(){
        System.out.println(" Name: " + name + "\nBranch: " + branch + "\nSalary: " + "Not Applicable");
    }
}
class Employee extends Person{
    int salary;
    Employee(String name, int salary){
        super(name, "Computer");
        this.salary = salary;
    }
    void display(){
        System.out.println(" Name: " + name + "\nBranch: " + branch + "\nSalary: " + salary);
    }
}
class Manager extends Employee{
    Manager(String name){
        super(name, 100000);
    }
    void display(){
        System.out.println(" Name: " + name + "\nBranch: " + branch + "\nSalary: " + salary);
    }
}