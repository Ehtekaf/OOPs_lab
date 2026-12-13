import java.util.Scanner;

class Student
{
    //instance variables
    int roll;
    String name, dept;
    String sub[] = new String[5];
    int marks[] = new int[5];

    //input method
    void input(Scanner sc)
    {
        System.out.print("Roll: ");
        roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        name = sc.nextLine();
        System.out.print("Dept: ");
        dept = sc.nextLine();

        System.out.print("Enter subject name and marks: ");
        for (int i = 0; i < sub.length; i++)
        {
            sub[i] = sc.nextLine();
            marks[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    //total marks method
    int total()
    {
        int sum = 0;
        for (int s : marks)
        {
            sum += s;
        }
        return sum;
    }

    //percentage method
    float percentage()
    {
        return (float)total() / marks.length;
    }

    //grade method
    char grade()
    {
        float p = percentage();
        if (p >= 90) return 'A';
        else if (p >= 80) return 'B';
        else if (p >= 70) return 'C';
        else if (p >= 60) return 'D';
        else if (p < 60 && p >= 0) return 'F';
        else return 'X';
    }

    //display method
    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Dept: " + dept);
        for (int i = 0; i < sub.length; i++)
        {
            System.out.println("Subject " + sub[i] + " : " + marks[i]);
        }
        System.out.println("Total Marks: " + total());
        System.out.println("Percentage: " + percentage());
        System.out.println("Grade: " + grade());
    }
}

public class StudentMain
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        Student s1 = new Student();
        s1.input(sc);
        s1.display();

        Student s2 = new Student();
        s2.input(sc);
        s2.display();
        
        sc.close();
    }
}