package sorting_algos;

public class SelectionSort {
    public static void sort(int[] nums){
        if(nums == null || nums.length <= 1) return;
        
        for(int i=0;i<nums.length;i++){
            int smallestIndex = i;
            
            for(int j=i+1;j<nums.length;j++){
                if(nums[j] < nums[smallestIndex]){
                    smallestIndex = j;
                }
            }
            //swap only if smallest found
            if(smallestIndex != i){
                int temp = nums[smallestIndex];
                nums[smallestIndex] = nums[i];
                nums[i] = temp;
            }
        }
    }
}
