package Question;

public class EmployeeSalaryCalculator {
    //3. Employee Salary Calculator (Constructor overloading and method overloading)
    //Create Employee with ID, name and basic salary. Provide a default and a parameterized constructor. Overload calculateSalary() to return the basic salary, and the basic salary plus a supplied bonus.
    public static void main(String[] args) {
        Employee obj = new Employee(1, "piyush", 8000);
        obj.display();
        System.out.println("Salary: " + obj.calculateSalary());
        System.out.println("With bonus: " + obj.calculateSalary(2000));
    }
}
class Employee {
    int id;
    String name;
    int salary;
    Employee(){

    }
    Employee(int id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary =salary;
    }
    int calculateSalary(){
        return salary;
    }
    int calculateSalary(int bonus){
        return salary + bonus;
    }
    void display(){
        System.out.println(id + " " + name + " " + salary);
    }
}