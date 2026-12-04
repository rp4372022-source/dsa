package sorting_algos;

public class MergeSort{
    public static void sort(int[] arr){
        if(arr == null || arr.length <= 1) return;
        
        mergeSort(arr);
    }

    private static void mergeSort(int[] arr){

        int length = arr.length;
        if(length <= 1) return; //no further division 
        int middle = length/2;
        int[] leftArr = new int[middle];
        int[] rightArr = new int[length-middle];


        int j=0; //index for rightArr (index for arr and left arr will be same)
        for(int i=0;i<length;i++){
            if(i < middle){
                leftArr[i] = arr[i];
            } else{
                rightArr[j] = arr[i];
                j++;
            }
        }

        mergeSort(leftArr);
        mergeSort(rightArr);
        merge(leftArr, rightArr, arr);
    }

    private static void merge(int[] leftArr, int[] rightArr, int[] arr){
        int leftSize = arr.length/2;
        int rightSize = arr.length-leftSize;

        int i=0, l=0, r=0;

        while(l < leftSize && r < rightSize){
            if(leftArr[l] < rightArr[r]){
                arr[i] = leftArr[l];
                l++;
            } else{
                arr[i] = rightArr[r];
                r++;
            }
            i++;
        }
        while(l < leftSize){
            arr[i] = leftArr[l];
            i++;
            l++;
        }
        while(r < rightSize){
            arr[i] = rightArr[r];
            i++;
            r++;
        }
    }
}