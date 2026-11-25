package Pattern.SlidingWindow;


// longest substring with same letter after replacement
public class question6 {

    public static void main(String[] args){

        System.out.println(longestSubstring("aaababaccbaaabdc" , 3));

    }

    public static int findMax(int[] arr){
        int max = Integer.MIN_VALUE ;
        for(int i = 0 ; i < arr.length ; i++){
            if( arr[i] > max){
                max = arr[i] ;
            }
        }
        return max ;
    }

    public static int longestSubstring(String str, int k){

        int low = 0 ;
        int res = Integer.MIN_VALUE ;
        int[] arr = new int[255] ;

        for(int high = 0 ; high  < str.length() ; high++){
            char ch =  str.charAt(high) ;
            arr[ch - 'A']++ ;

            int maxCount = findMax(arr) ;
            int len = high - low + 1 ;
            int diff = len - maxCount ;

            while( diff > k ){
                char leftChar = str.charAt(low) ;
                arr[leftChar - 'A']-- ;

                low++ ;

                maxCount = findMax(arr) ;
                len = high -  low + 1 ;
                diff = len - maxCount ;
            }

            len = high - low + 1 ;
            res = Integer.max(res, len) ;
        }
        return res ;
    }
}
