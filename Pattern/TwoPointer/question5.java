package Pattern.TwoPointer;

import java.util.Arrays;

public class question5 {

    // TripletSum

    public static void main() {

    }

    public static int tripletSumClosest(int[] arr, int k){

        Arrays.sort(arr);

        int result = arr[0] + arr[1] +  arr[2] ;

        for(int i = 0 ; i < arr.length ; i++){
            int left = i+1 ;
            int right = arr.length - 1 ;

            while(left < right){

                int sum = arr[i] + arr[left] + arr[right] ;

                if( k - sum <= k - result){
                    result = sum ;

                }

                if(sum == k){
                    return sum ;
                }
                if( sum < k ){
                    left++ ;
                }
                right-- ;
            }
        }
        return result ;
    }
}
