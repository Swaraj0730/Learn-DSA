package Pattern.KdanesAlgo;

public class question4 {

    public static void main(String[] args){

        int[] arr = {-3, -2, -3} ;
        System.out.println(maxSumCircularArray(arr));
    }

    public static int maxSumCircularArray(int[] arr){
        int maxSum = maxSubarraySum(arr) ;
        int minSum = minSubArraySum(arr) ;
        int totalSum = sum(arr) ;

        if( totalSum - minSum == 0 ){
            return maxSum ;
        }

        return Math.max(maxSum, totalSum - minSum) ;
    }

    public static int maxSubarraySum(int[] arr){
        int bestEnding = arr[0] ;
        int ans = arr[0] ;

        for(int i = 1 ; i < arr.length ; i++){
            int v1 = bestEnding + arr[i] ;
            int v2 = arr[i] ;
            bestEnding = Math.max(v1,v2) ;
            ans = Math.max(ans, bestEnding) ;
        }
        return ans  ;
    }

    public static int minSubArraySum(int[] arr){
        int bestEnding = arr[0] ;
        int ans = arr[0] ;

        for(int i = 1 ; i < arr.length ; i++){
            int v1 = bestEnding + arr[i] ;
            int v2 = arr[i] ;
            bestEnding = Math.min(v1,v2) ;
            ans = Math.min(ans, bestEnding) ;
        }
        return ans  ;
    }

    public static int sum(int[] arr){
        int sum = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
            sum += arr[i] ;
        }
        return sum ;
    }
}
