package sorting_algos;

public class BubbleSort {
    // compares number and swap it if prev num is bigger
    // repeats until arr is sorted
    public static void sort(int[] nums){
        if(nums == null) return;

        int unsortedUntil = nums.length;
        boolean swapped;
        do { 
            swapped = false;
            for(int i=0;i<unsortedUntil-1;i++){
                if(nums[i] > nums[i+1]){
                    int temp = nums[i];
                    nums[i] = nums[i+1];
                    nums[i+1] = temp;
                    swapped = true;
                }
            }
            unsortedUntil--;
        } while (swapped);
    }
}
