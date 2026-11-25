package Pattern.SlidingWindow;

// Maximum sum subarray of size k

public class question1 {

    public static void main(String[] args){

        int arr[] = {10, 20, 50, 60, 71} ;

        System.out.println(maximumSubarrayStr(arr, 2));

    }

    public static int maximumSubarray( int[] arr, int windowSize){


        int max = 0 ;
        int currentSum = 0 ;
        int low = 0 ;
        int high = 1 ;

        while( high < arr.length){
            currentSum = arr[low] + arr[high] ;
            max = Math.max(max, currentSum) ;
            low++ ;
            high++ ;

            currentSum = max - arr[low-1] ;

            if(high == arr.length){
                break ;
            }
            currentSum = currentSum + arr[high] ;
        }
        return max ;
    }

    public static int maximumSubarrayStr(int[] arr, int windowSize){

        int currentSum = 0 ;

        for(int i = 0 ; i < windowSize ; i++){
            currentSum += arr[i] ;
        }

        int max = currentSum ;

        for(int i = windowSize ; i < arr.length ; i++){

            currentSum = currentSum - arr[i - windowSize] ;
            currentSum = currentSum + arr[i] ;

            max = Math.max(max, currentSum);
        }
        return max ;
    }
}
