class Complex
{
    int real, imaginary;
    
    //default constructor
    Complex()
    {
        real = 0;
        imaginary = 0;
    }
    //parametrized constructor
    Complex(int real, int imaginary)
    {
        this.real = real;
        this.imaginary = imaginary;
    }

    void calculate(Complex c1, Complex c2)
    {
        int addReal = c1.real + c2.real;
        int addImaginary = c1.imaginary + c2.imaginary;
        System.out.println(addReal + " +  "+addImaginary+"i");
    }
}

public class ComplexMain
{
    public static void main(String[] args) 
    {        
        Complex c1 = new Complex(4, 3);
        Complex c2 = new Complex(5, 2);
        Complex c3 = new Complex();

        c3.calculate(c1, c2);
    }
}