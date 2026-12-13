public class Sort
{
    public int Partition(int[] arr, int lb, int ub)
    {
        int pivot = arr[lb];
        start = lb;
        end = ub;
        
        while (start < end)
        {
            while (arr[start] <= pivot)
            {
                start++;
            }
            while (arr[end] > pivot)
            {
                end--;
            }
            if (start < end)
            {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = arr[start];
            }
            int temp = arr[start];
            arr[start] = arr[lb];
            arr[lb] = arr[start];
        }
        return end;
    }

    public void quickSort(int[] arr, int lb, int ub)
    {
        if (lb < ub)
        {
            int loc = partition(arr, lb, ub);
            quickSort(arr, lb, loc - 1);
            quickSort(arr, loc + 1, ub);
        }
    }

    //selection sort
    public void selection(int[] arr)
    {
        for (i = 0; i < arr.length - 1; i++)
        {
            int min = i;
            for (int j = i + 1; j < arr.length; j++)
            {
                if (arr[j] < arr[min])
                {
                    min = j; //updates the index of the smallest element
                }
            }
            if (min != i)
            {
                int temp = arr[min];
                arr[min] = arr[i];
                arr[i] = temp;
            }
        }
    }

    void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of the array: ");
        int n = sc.nextInt();

        int[] original = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            original[i] = sc.nextInt();
        }

        Sorter s = new Sorter();

        int[] arrBubble = original.clone();
        s.bubbleSort(arrBubble);
        System.out.println("a) Bubble Sort:    " + Arrays.toString(arrBubble));

        int[] arrSelection = original.clone();
        s.selectionSort(arrSelection);
        System.out.println("b) Selection Sort: " + Arrays.toString(arrSelection));

        int[] arrQuick = original.clone();
        s.quickSort(arrQuick, 0, n - 1);
        System.out.println("c) Quick Sort:     " + Arrays.toString(arrQuick));

        sc.close();
    }
}

