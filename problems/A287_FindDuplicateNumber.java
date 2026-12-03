public class A287_FindDuplicateNumber {
    //approach -> create another array with arr.size-1 , put arr element on index-1 on other arr,
    // while filling if space occupied then return the element cuz thats duplicate
    public int findDuplicate(int[] nums) {
        int[] nums1 = new int[nums.length-1];
        for(int i=0;i<nums.length;i++){
            if(nums1[nums[i]-1] != 0) return nums[i];
            nums1[nums[i]-1] = nums[i];
        }
        return -1;
    }
    //create new arr with size given arr+1
    // increast the count by 1 in new arr index while iterating through current index
    // iterate again and if count > 1 then its duplicate return it
    public int findDuplicate1(int[] nums) {
        int count[]=new int[nums.length+1];
        for(int i=0;i<nums.length;i++)
            count[nums[i]]++;
        int ans=0;
        for(int i=1;i<count.length;i++)
        {
            if(count[i]>1){
            ans=i;
            break;
            }
        }
        return ans;
    }
}
