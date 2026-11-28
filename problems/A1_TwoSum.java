import java.util.HashMap;
import java.util.Map;

public class A1_TwoSum {
    // approach -> put ele in map, if map contains target-current element 
    // then return index of current element and map(target-current elememt) 
    // TC - O(n), SC - O(n)
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen = new HashMap<>();
        for(int i=0;i<nums.length;i++){

            Integer complement = seen.get(target-nums[i]);
            if(complement != null){
                return new int[]{complement, i};
            }
            seen.put(nums[i],i);
        }

        return new int[]{-1,-1};
    }

    //another approach is two pointers and sorting
    // sort the arr and move pointer accordingly
    // TC - O(nlong(n)), SC - O(1)
}
