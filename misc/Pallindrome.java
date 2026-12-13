import java.util.Arrays;
import java.util.Scanner;

public class Pallindrome 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean isPal = true;
        int start = 0;
        int end = n - 1;
        while (start <= end)
        {
            if (arr[start] != arr[end])
            {
                isPal = false;
                break;
            }
            start++;
            end--;
        }

        System.out.println("Array: " + Arrays.toString(arr));
        if (isPal)
        {
            System.out.println("Pallindrome");
        }
        else{
            System.out.println("Not Pallindrome");
        }

        sc.close();

    }
}
