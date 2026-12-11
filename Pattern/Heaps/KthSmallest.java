package Pattern.Heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallest {

    public static void main(String[] args){

        int[] nums = {10, 5, 4, 3, 48, 6, 2, 33, 53, 10} ;
        System.out.println(findKtSmallestElement(nums, 3 ));

    }

    public static int findKtSmallestElement(int[] nums, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()) ;

        for(int i= 0 ; i < k ; i++){
            pq.add(nums[i]) ;
        }

        for( int i = k ; i < nums.length ; i++){
            if(nums[i] >= pq.peek()){
                continue;
            }
            pq.poll() ;
            pq.add(nums[i]);
        }
        return pq.peek() ;
    }
}
