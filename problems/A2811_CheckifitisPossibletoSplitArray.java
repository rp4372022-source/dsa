import java.util.List;

public class A2811_CheckifitisPossibletoSplitArray {
    /*we going to split arr until length is 2 , if any length 2 has sum >= m then we can split arr
    so iterate to find if sum of consecutive ele >= m then return true otherwise false */
    public boolean canSplitArray(List<Integer> nums, int m) {
        if(nums.size() <= 2) return true;

        for(int i=0;i<nums.size()-1;i++){
            if(nums.get(i)+nums.get(i+1) >= m){
                return true;
            }
        }

        return false;
    }

}
