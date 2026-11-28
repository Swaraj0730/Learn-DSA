package Pattern.KdanesAlgo;

public class question1 {

    public static void main() {

        int[] arr = {-2, 1, -3, 4, -1, 2} ;
        System.out.println(maxSubArraySum(arr));
        System.out.println(maxSubArrayProduct(arr));

    }

    public static int maxSubArraySum(int[] arr){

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

    public static int maxSubArrayProduct(int[] arr){

        int maxEnding = arr[0] ;
        int minEnding = arr[0] ;
        int res = arr[0] ;

        for(int i = 1 ; i < arr.length ; i++){
            int v1 = arr[i] ;
            int v2 = arr[i] * maxEnding ;
            int v3 = arr[i] * minEnding ;

            maxEnding = Math.max(v1, Math.max(v2, v3)) ;
            minEnding = Math.min(v1, Math.min(v2, v3)) ;
            res = Math.max(res, Math.max(minEnding, maxEnding)) ;
        }
        return res ;
    }
}
