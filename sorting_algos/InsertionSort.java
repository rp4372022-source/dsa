package sorting_algos;

public class InsertionSort {
    public static void sort(int[] nums){
        if(nums == null || nums.length <= 1) return;
        
        for(int i=1;i<nums.length;i++){
            if(nums[i-1] > nums[i]){
                int key = nums[i];
                
                int j=i-1;
                while(j >= 0 && nums[j] > key){
                    nums[j] = nums[j-1];
                    j--;
                }
                nums[j+1] = key;
            }
        }
    }
}
