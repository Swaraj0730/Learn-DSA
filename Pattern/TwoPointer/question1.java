package Pattern.TwoPointer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

// Two Sum
public class question1 {

    public static void main() {

        int[] arr = {3, 2, 4} ;
        //System.out.println(TwoSum(arr, 18));
        //System.out.println(TwoSumI(arr, 22));
        System.out.println(TwoSumII(arr,6));

    }

    public static boolean TwoSum(int[] arr, int target){

        if(arr.length == 0 ){
            return false ;
        }

        for(int i = 0 ; i < arr.length ; i++) {
            int num = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (i != j) {
                    if (arr[i] + arr[j] == target) {
                        return true;
                    }
                }
            }
        }
        return false ;
    }

    public static boolean TwoSumI(int[] arr, int k){

        if(arr.length == 0){
            return false ;
        }

        Set<Integer> set = new HashSet<>();

        for(int i = 0 ; i < arr.length ; i++){
            set.add(arr[i]);
        }

        for(int i = 0 ; i < arr.length ; i++){
            if(set.contains(k - arr[i])){
                return true ;
            }
        }
        return false ;
    }

    public static boolean TwoSumII(int arr[], int k){

        if(arr.length == 0 ){
            return  false ;
        }

        Arrays.sort(arr) ;

        int start = 0 ;
        int end = arr.length - 1 ;

        while(start < end){

            int sum = arr[start] + arr[end] ;

            if( sum == k ){
                return true ;
            }
            else if( sum < k ){
                start++ ;
            }
            else{
                end-- ;
            }
        }
        return false ;
    }
}
