package Pattern.KdanesAlgo;

public class question2 {

    public static void main(String[] args){

        int arr[]  = {1, -2, 0, 3} ;
        System.out.println(MaxSubarraySumWithOneDeletion(arr));

    }

    public static int MaxSubarraySumWithOneDeletion(int[] arr){

        int res = arr[0];
        int oneDelete = 0 ;
        int noDelete = arr[0] ;

        for(int i = 1 ; i < arr.length ; i++ ) {

            int prevNoDelete = noDelete;
            noDelete = Math.max(arr[i], noDelete + arr[i]);
            oneDelete = Math.max(prevNoDelete, oneDelete + arr[i]);
            res = Math.max(res, Math.max(noDelete, oneDelete)) ;
        }

        return res ;
    }
}
