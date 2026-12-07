package Pattern.Heaps;

import java.util.PriorityQueue;

public class KthLargest {
    public static void main(String[] args){

        int[] nums = {3, 2, 1, 5, 6, 4} ;
        int k = 3 ;

        System.out.println(kthLargest(nums, k));

    }

    public static int kthLargest(int[] arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>() ;

        for(int i = 0 ; i < k ; i++){
            pq.add(arr[i]);
        }

        for(int i = k ; i < arr.length ; i++) {
            if (arr[i] <= pq.peek()) {
                continue;
            }
            pq.poll();
            pq.offer(arr[i]);
        }
        return pq.peek() ;
    }
}
