import java.util.Arrays;
import sorting_algos.BubbleSort;

public class Test {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        BubbleSort.sort2(arr);
        System.out.println(Arrays.toString(arr));
    }
}
