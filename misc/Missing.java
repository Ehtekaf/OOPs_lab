public class Missing
{
    public static void main(String[] args) {
        int arr[] = {1,2,5,4,6};
        int n = arr.length + 1;
        int sum = n*(n+1)/2;
        for (int i: arr)
        {
            sum-=i;
        }
        System.out.println("missing: " + sum);
    }
    
}