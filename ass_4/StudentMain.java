abstract class Student
{
    String name;

    Student(String name)
    {
        this.name = name;
    }

    abstract double getPercentage();

    void display()
    {
        System.out.println("----------------");
        System.out.println("Name: " + name);
        System.out.println("Percentage: " + getPercentage());
    }
}

class ScienceStudent extends Student
{
    int marks[];
    ScienceStudent(String name, int marks[])
    {
        super(name);
        this.marks = marks;
    }
    double getPercentage()
    {
        double total = 0;
        for (int i = 0; i < marks.length; i++)
        {
            total += marks[i];
        }
        return (total / marks.length);
    }

    @Override
    void display()
    {
        super.display();
        System.out.println("Marks: ");
        for (int i = 0; i < 3; i++)
        {
            System.out.println(marks[i]);
        }
    }
}

class ArtsStudent extends Student
{
    int sub[] = new int[4];

    ArtsStudent(String name, int sub[])
    {
        super(name);
        this.sub = sub;
    }

    double getPercentage()
    {
        double total = 0;
        for (int i = 0; i < sub.length; i++)
        {
            total += sub[i];
        }
        return total / sub.length;
    }

    @Override
    void display()
    {
        super.display();
        System.out.println("Marks: ");
        for (int i = 0; i < 4; i++)
        {
            System.out.println(sub[i]);
        }
    }
}

public class StudentMain
{
    public static void main(String[] args) 
    {
        Student stud;
        stud = new ScienceStudent("Ehtekaf", new int[]{92,89,97});
        stud.display();
        
        stud = new ArtsStudent("David", new int[]{45,56,67,78});
        stud.display();
    }
}