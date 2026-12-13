import java.util.Scanner;

class BankAccount
{
    String name;
    long number;
    double balance;
    
    void input(Scanner sc)
    {
        System.out.println("Name");
        name = sc.nextLine();

        System.out.println("Number");
        number = sc.nextLong();
        sc.nextLine();

        System.out.println("Balance");
        balance = sc.nextDouble();
        sc.nextLine();
    }

    double deposit(double dep)
    {
        return balance += dep;
    }

    double withdraw(double wid)
    {
        if (wid > balance) return -1.0;
        return balance -= wid;
    }

    void display()
    {
        System.out.println("Amount: " + balance);
    }
}

public class BankMain
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        BankAccount bnk = new BankAccount();
        bnk.input(sc);
        bnk.display();

        bnk.deposit(2000);
        bnk.withdraw(500);

        bnk.display();

        sc.close();
    }
}