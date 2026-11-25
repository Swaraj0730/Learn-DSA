package Mis;
import java.util.HashMap;

public class longestSunarray {

    public static int longestSubarray(int nums[] , int k){

        HashMap<Integer,Integer> map = new HashMap<>() ;

        int sum = 0 ;
        int maxLen = 0 ;

        for(int i = 0 ; i < nums.length ; i++){
            sum += nums[i];

            if(sum == k){
                maxLen = i+1 ;
            }

            if(map.containsKey(sum-k)){
                int len = i-map.get(sum-k);
                maxLen = Math.max(maxLen,len);
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        return maxLen ;
    }

    public static void main(Strings[] args) {

        int nums[] = {10, 5, 2, 7, 1, 9};
        int k = 15 ;
        
        int res = longestSubarray(nums, k);
        System.out.println(res);

    }
    
}
