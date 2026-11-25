package Pattern.SlidingWindow;

public class question2 {

    public static void main(String[] args){

        int arr[] = {1,12,-5,-6,50,3} ;
        System.out.println(findMaxAverage(arr, 4));

    }

    public static double findMaxAverage(int[] arr, int k ){

        double sum = 0 ;

        for(int i = 0 ; i < k ; i++){
            sum += arr[i] ;
        }

        double currentAvg = sum/k;
        double maxAverage = currentAvg ;

        for( int i = k ; i < arr.length ; i++ ){
            sum  = sum - arr[ i - k ] ;
            sum = sum + arr[i] ;
            currentAvg = sum / k ;

            maxAverage = Math.max(currentAvg, maxAverage) ;
        }
        return maxAverage ;
    }
}
