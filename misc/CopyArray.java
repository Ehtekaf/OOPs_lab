import java.util.Scanner;
import java.util.Arrays;

public class CopyArray
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        //array declaration and input
        System.out.println("Enter size: ");
        int size = sc.nextInt();

        System.out.println("Enter array elements: ");
        int arr[] = new int[size];
        for (int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        //range input
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Enter m: ");
        int m = sc.nextInt();

        if (n > m || n < 1 || m > size)
        {
            System.out.println("Invalid");
        }
        else
        {
            int cpy[] = Arrays.copyOfRange(arr, n-1, m);
            System.out.println("Original: " + Arrays.toString(arr));
            System.out.println("Copied: " + Arrays.toString(cpy));
        }

        sc.close();
    }
}