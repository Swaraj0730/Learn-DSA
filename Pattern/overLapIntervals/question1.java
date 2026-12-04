package Pattern.overLapIntervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class question1 {

    public static void main(String[] args){

        List<List<Integer>> intervals = new ArrayList<>();

        intervals = Arrays.asList(
                    Arrays.asList(1, 4),
                    Arrays.asList(0, 0)

        );
        int[][] interval = {{1, 4}, {0, 0}};
        System.out.println(mergeInterval(intervals));
        int[][] ans = merge(interval) ;

        for(int i = 0 ; i < ans.length ; i++){
            for(int j = 0 ; j < ans[0].length ; j++ ) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.print("  ");
        }
    }

    public static List<List<Integer>> mergeInterval (List<List<Integer>> list){

        List<List<Integer>> merged = new ArrayList<>() ;
        list.sort((a,b)-> Integer.compare(a.get(0), b.get(0)));

        int start =  list.get(0).get(0) ;
        int end = list.get(0).get(1);

        for(int i = 1; i < list.size()  ; i++){
            List<Integer> inter = new ArrayList<>() ;
            int start2 = list.get(i).get(0) ;
            int end2 =  list.get(i).get(1)  ;

            if(start2 <= end ){
                inter.add(start) ;
                inter.add(Math.max(end, end2)) ;
            }
            else {

                inter.add(start) ;
                inter.add(end) ;

                merged.add(inter) ;

                inter = new ArrayList<>() ;
                inter.add(start2) ;
                inter.add(end2) ;
            }

            start = inter.getFirst() ;
            end = inter.getLast() ;
        }
        merged.add(Arrays.asList(start, end)) ;

        return merged ;
    }

    public static int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[][] merged = new int[intervals.length][2] ;

        int start = intervals[0][0] ;
        int end = intervals[0][1] ;
        int index = 0 ;

        for( int i = 1 ; i < intervals.length ; i++){

            int[] inter = new int[2] ;
            int newStart = intervals[i][0] ;
            int newEnd = intervals[i][1] ;

            if( newStart <= end ) {
                start  = Math.min(start, newStart);
                end = Math.max(end, newEnd);
            }

            else{
                inter[0] = start ;
                inter[1] = end ;

                merged[index] = inter ;
                index++ ;

                start = newStart ;
                end = newEnd ;
            }
            merged[index] = new int[]{start, end} ;
        }
        return Arrays.copyOf(merged, index + 1) ;
    }
}
