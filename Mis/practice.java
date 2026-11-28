package Mis;

import java.util.HashMap;

public class practice{


    public static void main(String[] args) {

        String s = "aacc" ;
        String t = "ccac" ;

        System.out.println(isAnagram(s, t));

    }

    public static boolean isAnagram(String s, String t) {

        if(s.length() == 0 || t.length() == 0 ){
            return false ;
        }

        if(s.length() != t.length()){
            return false ;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        char[] arr = s.toCharArray() ;

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch , 0 ) + 1) ;
        }
        System.out.println(map);

        for(char ch : t.toCharArray()){
            if(!map.containsKey(ch)){
               return false ;
            }
            map.put(ch, map.get(ch) - 1 );
            if( map.get(ch) == 0){
                map.remove(ch) ;
            }
        }
        return map.isEmpty() ;
    }
}
