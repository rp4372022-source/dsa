package prefix_sum;
/*store the prefix sum and then just prefi[right]-prefix[left-1] to get actual result without iterations*/
public class A303_RangeSumQueryImmutable {
    class NumArray {
        int[] sumArr;

        public NumArray(int[] nums) {
            sumArr = new int[nums.length];
            int sum = 0;
            for(int i=0;i<nums.length;i++){
                sum += nums[i];
                sumArr[i] = sum;
            }    
        }
        
        public int sumRange(int left, int right) {
            return left == 0 ? sumArr[right] : sumArr[right]-sumArr[left-1];
        }
    }
}
