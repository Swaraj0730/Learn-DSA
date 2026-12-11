package Pattern.Heaps;


import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

// IPO
public class leetcode502 {

    static class Pair{
        int profits ;
        int capitals ;

        Pair(int p , int c){
            this.profits = p ;
            this.capitals = c ;
        }
    }

    public static void main(String[] args){

        int k = 2 ;
        int w = 0 ;
        int[] profits = {1, 2, 3} ;
        int[] capitals = {0, 1, 1} ;
        System.out.println(findMaximizedCapital(k, w, profits, capitals));
    }

    public static int findMaximizedCapital(int k, int w, int[] profits, int[] capitals) {
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
                (a,b)-> a.capitals - b.capitals); // use it to find the minimum capital

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>( // max heap used for profits
                Collections.reverseOrder()
        );

        for(int i = 0 ; i < profits.length ; i++ ){
            minHeap.add(new Pair(profits[i], capitals[i])) ;
        }
        for(int i = 0 ; i < k ; i++ ){

            while(!minHeap.isEmpty() && minHeap.peek().capitals <= w){
                maxHeap.offer(minHeap.poll().profits);
            }
            if( maxHeap.isEmpty() ){
                break ;
            }
            w += maxHeap.poll() ;
        }

        return w ;
    }
}
