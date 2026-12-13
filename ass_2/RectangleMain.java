class Rectangle
{
    int length, breadth;

    Rectangle()
    {
        length = 0;
        breadth = 0;
    }
    Rectangle(int length, int breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }

    int area()
    {
        return length * breadth;
    }
    int perimeter()
    {
        return 2*(length + breadth);
    }
}

public class RectangleMain 
{
    public static void main(String[] args) 
    {
        Rectangle r1 = new Rectangle();
        System.out.println("area: " + r1.area() + " and Perimeter: " + r1.perimeter());
        Rectangle r2 = new Rectangle(4,2);
        int ari = r2.area();
        System.out.println("area :" + ari);
        int peri = r2.perimeter();    
        System.out.println("perimeter: " + peri);
    }
    
}