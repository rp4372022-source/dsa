package searching_algos;
public class A69_SqrtX {
    
    public static int mySqrt(int x) {
        int low = 2;
        int high = x/2;

        while(low <= high){
            int mid = low+ (high-low)/2;
            mid *= mid;
            if(mid == high){
                return mid;
            }else if(mid < high){
                low = mid+1;
            } else {
                high = mid-1;
            }
        }

        return low;
    }
    public static int mySqrt1(int x) {
        x = Math.abs(x);

        int index = -1;
        long minDiff = Long.MAX_VALUE; 
        for(int i=0;i<=x;i++){
            long hit = i*i;
            long currDiff = Math.abs(x-hit);
            System.out.println(i +" cd : "+currDiff+" md : "+minDiff);
            if(currDiff < minDiff){
                minDiff = currDiff;
                index = i;
            }
            
            if(hit == x) return i;
        }

        return minDiff == 0 ? index : index-1;        
    }


    public static void main(String[] args) {
        System.out.println(mySqrt1(8));
    }
}