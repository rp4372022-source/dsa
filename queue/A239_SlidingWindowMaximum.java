import java.util.ArrayDeque;
import java.util.Deque;

public class A239_SlidingWindowMaximum {
    //keepign index in desc order
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Deque<Integer> queue = new ArrayDeque<>();

        for(int i=0;i<nums.length;i++){
            // removing elements small that current one 
            while(!queue.isEmpty() && nums[queue.peekLast()] <= nums[i])
                queue.pollLast();
            queue.addLast(i);

            if(queue.peekFirst() <= i-k) queue.pollFirst(); //removing ele which falls outside window
            if(i >= k-1) res[i-k+1] = nums[queue.peekFirst()];
        }

        return res; 
    }
}
