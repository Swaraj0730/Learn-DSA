package Pattern.prefixSum;

import java.util.Arrays;

public class prefixsum {
    static void main() {

        int[] arr = {2, 4, 6, 7, 4, 7, 2, 10} ;
        int[] prefixSum = new int[arr.length] ;
        prefixSum[0] = arr[0] ;

        for( int i = 1 ; i < arr.length ; i++){
            prefixSum[i] =  prefixSum[i-1] + arr[i];
        }
        System.out.println(Arrays.toString(prefixSum));
    }
}
