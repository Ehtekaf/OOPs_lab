class Person
{
    String name;
    int age;

    Person()
    {
        name = "Hulk";
        age = 0;
    }
    Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person
{
    int id;
    double salary;

    Employee()
    {
        super();
        id = 0;
        salary = 0.0;
    }
    Employee(String name, int age, int id, double salary)
    {
        super(name, age);
        this.id = id;
        this.salary = salary;
    }
}

class Manager extends Employee
{
    String dept;
    Manager()
    {
        super();
        dept = "party!";
    }
    Manager(String name, int age, int id, double salary, String dept)
    {
        super(name, age, id, salary);
        this.dept = dept;
    }
    void display()
    {
        System.out.println("---------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Id: " + id);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + dept);
    }
}

public class ManagerMain
{
    public static void main(String[] args) 
    {
        Manager man = new Manager("Ehtekaf", 21, 101, 200000, "SDE");
        man.display();

        Manager manly = new Manager();
        manly.display();
    }
    
}