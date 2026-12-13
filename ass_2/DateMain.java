class Date
{
    int day, month, year;

    Date()
    {
        day = month = year = 0;
    }
    Date(int day, int month, int year)
    {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean valid()
    {
        int max_days;

        if (day < 1 || month < 1 || month > 12 || year < 1)
            return false; 
        
        //february   
        else if (month == 2)
        {      
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
            {
                max_days = 29;
            }
            else
            {
                max_days = 28;
            }
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11)
        {
            max_days = 30;
        }
        else
        {
            max_days = 31;
        }

        if (day <= max_days)
            return true;
        else
            return false;
    }

    void display()
    {
        if(valid())
        {
            System.out.printf("%02d/%02d/%04d\n", day, month, year);
        }
        else
        {
            System.out.println("Invalid date");
        }
    }


}

public class DateMain
{
    public static void main(String[] args) 
    {
        Date d = new Date(15,2,2005);
        Date d1 = new Date(29,2,2005);
        
        d.display();
        d1.display();

    }
}