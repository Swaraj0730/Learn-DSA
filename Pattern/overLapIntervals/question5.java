package Pattern.overLapIntervals;

import java.util.Arrays;

public class question5 {

    public static void main(String[] args){
        int[][] intervals = {{1, 100},{11, 22}, {1, 11}, {2, 12}} ;
        System.out.println(eraseOverlapIntervals(intervals));
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) ->
            Integer.compare(a[1], b[1]) );

        int end = intervals[0][1] ;
        int count = 0 ;

        for( int i = 1 ; i < intervals.length ; i++ ) {

            if (intervals[i][0]< end) {
                count++;
            } else {
                end = intervals[i][1];
            }
        }
        return count ;
    }
}
