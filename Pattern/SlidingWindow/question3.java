package Pattern.SlidingWindow;

public class question3 {
    public static void main(String args[]){

        int[] arr = {1, 4, 5, 7, 8, 8, 10} ;
        System.out.println(minimumSizeSubarray(arr, 13));

    }

    public static int minimumSizeSubarray(int[] arr ,int target){

        int left = 0 ;
        int minLen = Integer.MAX_VALUE ;
        int sum = 0 ;

        for (int right = 0 ; right < arr.length ; right++) {
            sum += arr[right] ;

            while( sum >= target ){
                minLen = Math.min(minLen, right - left + 1) ;
                sum -= arr[left] ;
                left++ ;
            }
        }
        return (minLen == Integer.MAX_VALUE) ? 0 : minLen ;
    }
}
