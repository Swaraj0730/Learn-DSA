package Pattern.overLapIntervals;

import java.util.Arrays;

public class question2 {

    public static void main(String[] args){

        int[][] intervals = {{1,3},{9,11},{13,17},{19,20}} ;
        int[] toFit = {4,10};

       int[][] ans = (insert(intervals, toFit));

       for(int[] i : ans ) {
           System.out.print(Arrays.toString(i) + " ");

       }
    }


    public static int[][] insert(int[][] intervals, int[] newInterval) {

        int[][] merged = new int[intervals.length + 1][2];
        int k = 0;
        boolean isInserted = false;


        for (int i = 0; i < intervals.length; i++) {

            if (!isInserted && intervals[i][0] >= newInterval[0]) {
                merged[k] = newInterval;
                isInserted = true;
                k++ ;
            }

            merged[k] = intervals[i];
            k++ ;
        }

        if (!isInserted) {
            merged[k] = newInterval;
            k++ ;
        }


        int[][] ans = new int[k][2];
        int index = 0;

        int start = merged[0][0];
        int end = merged[0][1];

        for (int i = 1; i < k; i++) {

            int newStart = merged[i][0];
            int newEnd = merged[i][1];

            if (newStart <= end) {
                end = Math.max(end, newEnd);
            } else {
                ans[index++] = new int[]{start, end};

                start = newStart;
                end = newEnd;
            }
        }

        ans[index++] = new int[]{start, end};

        return Arrays.copyOf(ans, index);
    }
}

