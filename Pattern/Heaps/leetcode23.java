package Pattern.Heaps;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;

// Merge K Sorted lists
public class leetcode23 {

    public static void main(String[] args){

        LinkedList<Integer> lists[] = new LinkedList[] {
                new LinkedList<>(Arrays.asList(1, 4, 5)),
                new LinkedList<>(Arrays.asList(4, 3, 6)),
                new LinkedList<>(Arrays.asList(5, 4))
        };

        System.out.println(mergeKLists(lists));
    }

    public static LinkedList<Integer> mergeKLists(LinkedList<Integer> lists[]) {

        int len = lists.length ;
        LinkedList<Integer> ans = new LinkedList<>() ;

        PriorityQueue<Integer> pq = new PriorityQueue<>() ;
        for( LinkedList<Integer> list : lists ){
           for(int i : list) {
               pq.add(i);
           }
        }

        while(!pq.isEmpty()){
            ans.add(pq.poll());
        }

       return ans ;
    }
}
