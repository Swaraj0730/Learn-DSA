package Pattern.Heaps;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

//LAST STONE WEIGHT
public class leetcode1046 {

    public static void main(String[] args){
        int[] arr = {2, 7, 4, 1, 8 ,1};
        System.out.println(lastStoneWeight(arr));
    }

    public static int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones){
            heap.offer(stone) ;
        }

        while (heap.size() > 1) {

            Integer v1 = heap.poll();
            Integer v2 = heap.poll();

            if(v1 != v2){
                heap.add(v1 - v2) ;
            }
        }
        return heap.isEmpty() ? 0 : heap.poll() ;
    }
}
