package Pattern.overLapIntervals;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class question3 {

    public static void main(String[] args){

        int[][] firstList = {{10,12},{18,19}} ;
        int[][] secondList = {{1,6},{8,11},{13,17},{19,20}} ;

        int[][] ans = intervalIntersection(firstList, secondList) ;
        for(int[] i : ans ){
            System.out.print(Arrays.toString(i) + " ");
        }

    }

    public static int[][] intervalIntersection(int[][] firstList, int[][] secondList){

        int i = 0 ;
        int j = 0 ;
        int list[][] = new int[firstList.length + secondList.length][2] ;
        int k = 0 ;

        while( i < firstList.length && j < secondList.length) {

            int start1 = firstList[i][0];
            int end1 = firstList[i][1];
            int start2 = secondList[j][0];
            int end2 = secondList[j][1];

            int s = Math.max(start1, start2);
            int e = Math.min(end1, end2);

            if ( s <= e ){
                list[k++] = new int[]{s, e} ;
            }

            if( end1 <= end2 ){
                i++;
            }
            else{
                j++ ;
            }
        }
        return Arrays.copyOf(list, k);
    }
}
