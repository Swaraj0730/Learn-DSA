package Pattern.KdanesAlgo;

public class question3 {

    public static void main(String[] args) {
        int[] arr = {2, -5, 1, -4, 3, 2} ;

        System.out.println(absoluteSubarraySum(arr));

    }

    public static int absoluteSubarraySum(int[] arr){
        int v1 = maxSubarraySum(arr) ;
        int v2 = minSubArraySum(arr) ;

        return Math.max(Math.abs(v1), Math.abs(v2)) ;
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
}
