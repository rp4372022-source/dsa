import java.util.Arrays;
import sorting_algos.SelectionSort;

public class Test {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        // BubbleSort.sort(arr);
        SelectionSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
