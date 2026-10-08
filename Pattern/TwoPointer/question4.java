package Pattern.TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

// triplet sum

public class question4 {

    public static void main(String[] args){

        int[] arr = {-1, -1, 0, 1, 2, 4} ;

        System.out.println(threeSum(arr, 0));

        System.out.println(threeSumClosest(arr, 0));

    }

    public static int threeSumClosest(int[] arr, int target){

        Arrays.sort(arr) ;
        int n = arr.length ;

        int result = arr[0] + arr[1] + arr[2] ;


        for(int i = 0 ; i < n-2 ; i++){
            int left = i + 1 ;
            int right = n - 1 ;

            while( left < right){
                int sum = arr[left] + arr[right] + arr[i] ;

                if(Math.abs(target-sum) < Math.abs(target-result)) {
                    result = sum;
                }

                if( sum == target ){
                    return target ;
                }
                else if( sum < target ){
                    left++;
                }
                else{
                    right-- ;
                }
            }
        }
        return result ;
    }


    public static List<List<Integer>> threeSum(int[] arr, int target){

        List<List<Integer>> ans = new ArrayList<>() ;

        for(int i = 0 ; i < arr.length - 2 ; i++) {

            if( i > 0 && arr[i] == arr[i-1]){
                continue;
            }

            int left = i+1 ;
            int right = arr.length - 1 ;

            while(left < right){
                int sum = arr[i] + arr[left] + arr[right] ;

                if(sum == target){
                    ans.add(Arrays.asList(
                            arr[i],
                            arr[left],
                            arr[right]
                    ));

                    while( left < arr.length && arr[left] == arr[left+1]){
                        left++ ;
                    }

                    while( right > 0 && arr[right] == arr[right-1]){
                        right-- ;
                    }

                    left++ ;
                    right-- ;
                }

                else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return ans ;
    }
}
