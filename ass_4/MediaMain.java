class Media 
{
    String title;
    double price;

    Media(String title, double price)
    {
        this.title = title;
        this.price = price;
    }

    void display()
    {
        System.out.println("-------------------");
        System.out.println("Title: " + title);
        System.out.println("Price : Rs. " + price);
    }
}

class Book extends Media
{
    int pages;

    Book(String title, double price, int pages)
    {
        super(title, price);
        this.pages = pages;
    }

    void display()
    {
        super.display();
        System.out.println("Pages: " + pages);
    }
}

class Tape extends Media
{
    double duration;

    Tape(String title, double price, double duration)
    {
        super(title, price);
        this.duration = duration;
    }

    void display()
    {
        super.display();
        System.out.println("Duration: " + duration + " min");
    }
}

public class MediaMain
{
    public static void main(String[] args) 
    {
        Media obj;
        obj = new Book("The Idiot", 550, 1500); 
        obj.display();

        obj = new Tape("The Cure", 100, 3.23);
        obj.display();

    }
}