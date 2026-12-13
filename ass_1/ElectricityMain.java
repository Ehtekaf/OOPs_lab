import java.util.Scanner;

class Electricity
{
    String name; 
    int unit, id;

    void input(Scanner sc)
    {
        System.out.println("Name");
        name = sc.nextLine();

        System.out.println("ID");
        id = sc.nextInt();
        sc.nextLine();

        System.out.println("Units Consumed");
        unit = sc.nextInt();
        sc.nextLine();
    }

    int calculate()
    {
        if (unit < 0)   return -1;
        else if (unit <= 100)   return (5 * unit);
        else if (unit <= 200)   return (5 * 100) + (7 * (unit - 100));
        else                    return (5 * 100) + (7 * 100) + (10 * (unit - 200));
    }

    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("Bill Amount: " + calculate());
    }
}

public class ElectricityMain
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        Electricity elec = new Electricity();
        elec.input(sc);
        elec.display();

        sc.close();
    }   
}