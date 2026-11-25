package Pattern.SlidingWindow;

import java.util.HashMap;
import java.util.Map;

// longest substring with k substring
public class question4 {

    public static void main(String[] args){

        System.out.println(longestKSubstr("aabacberdfdd" , 3));

    }

    public static int longestKSubstr(String s, int k){

        int n = s.length() ;
        int low = 0 ;
        int res = -1 ;
        Map<Character, Integer> map = new HashMap<>() ;

        for(int high = 0 ; high < n ; high++){
            char c = s.charAt(high) ;
            map.put(c, map.getOrDefault(c, 0) + 1) ;

            while( map.size() > k ){
                char leftChar = s.charAt(low) ;
                map.put(leftChar, map.get(leftChar) - 1) ;
                if( map.get(leftChar) == 0 ){
                    map.remove(leftChar) ;
                }
                low++ ;
            }
            if( map.size() == k ){
                res = Math.max(res, high - low + 1) ;
            }
        }
        return res ;
    }
}
