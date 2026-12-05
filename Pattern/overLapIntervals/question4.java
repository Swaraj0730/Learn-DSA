package Pattern.overLapIntervals;

public class question4 {

    public static void main(String[] args){

        int[][] intervals = {{1,6},{8,11},{13,17},{19,20}} ;
        System.out.println(isOverLapping(intervals));
    }

    public static boolean isOverLapping (int[][] intervals){

        int start = intervals[0][0] ;
        int end = intervals[0][1] ;

        for( int i = 1 ; i < intervals.length ; i++ ){

            int newStart =  intervals[i][0] ;
            int newEnd = intervals[i][1] ;

            if(newStart <= end ){
                return true ;
            }

            start = newStart ;
            end = newEnd ;
        }
        return false ;
    }
}
