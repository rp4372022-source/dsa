package searching_algos;

public class A74_Search2DMatrix {
    /* approach -> first find the row in which the target may present
    then it that row apply the binary search */
    public boolean searchMatrix(int[][] matrix, int target) {
        int low = 0;
        int high = matrix.length-1;

        while(low <= high){

            int mid = low + (high-low)/2;
            int left = 0;
            int right =  matrix[mid].length-1;
            
            if(matrix[mid][left] > target){
                high = mid-1;
            } else if (matrix[mid][right] < target){
                low = mid+1;
            } else {
                int mid1 = 0;
                while(left <= right){
                    mid1 = left + (right-left)/2;

                    if(matrix[mid][mid1] == target) return true;
                    else if(matrix[mid][mid1] < target){
                        left = mid1+1;
                    } else {
                        right = mid1-1;
                    }
                }
                return false;
            }
        }
        return false;
    }
}
