package sorting_algos;

public class QuickSort {
    public static void sort(int[] arr, int low, int high) {

        if (low < high) {
            int partition = partition(arr, low, high);
            sort(arr, low, partition - 1);
            sort(arr, partition + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pvt = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pvt) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
}

//Time Complexity. Runs in O(nlog n) on average, but degrades to O(n^2) 
// if the array is already sorted or reverse-sorted 
// because the last element is always chosen as the pivot.
//Space Complexity. Uses (O(log n) auxiliary stack space on average for recursive calls.

// Topics to explore
// Randomized 3 way quick sort