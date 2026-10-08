package Pattern.TwoPointer;

import java.util.*;

public class question3 {


    public static void main(String[] args) {

        int[] arr = {-4,-1,0,3,10} ;

        int[] ans = squareOfArrayII(arr) ;

        System.out.println(Arrays.toString(ans));



    }

    public static int[] squareOfArray(int[] arr){

        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = arr[i] * arr[i] ;
        }
        Arrays.sort(arr) ;

        return arr ;
    }

    public static int[] squareOfArrayI(int[] arr){

        List<Integer> pos = new ArrayList<>() ;
        List<Integer> neg = new ArrayList<>() ;

        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] >= 0 ){
                pos.add(arr[i] * arr[i]);
            }
        }
        System.out.println(pos);

        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] < 0 ){
                neg.add(arr[i] * arr[i]) ;
            }
        }
        Collections.reverse(neg);
        System.out.println(neg);

        int[] ans = new int[pos.size() + neg.size()] ;

        if(pos.isEmpty()){
            for(int i = 0; i < neg.size() ; i++ ){
               ans[i] = neg.get(i);
            }
        }

        if(neg.isEmpty()){
            for(int i = 0 ; i < pos.size() ; i++ ){
                ans[i] = pos.get(i);
            }
        }

        int i =  0 ;
        int j = 0 ;
        int id = 0 ;

        while( i < pos.size() && j < neg.size()){
            if(pos.get(i) <= neg.get(j)){
                ans[id] = pos.get(i);
                id++ ;
                i++ ;
            }
            else{
                ans[id] = neg.get(j);
                id++ ;
                j++ ;
            }
        }

        while( i < pos.size()){
            ans[id] = pos.get(i);
            id++ ;
            i++ ;
        }

        while( j < neg.size()){
            ans[id] = neg.get(j);
            id++ ;
            j++ ;
        }

        return ans  ;
    }

    public static int[] squareOfArrayII(int[] arr){

        if(arr.length < 1) {
            return arr ;
        }

        int i = 0 ;
        int j = arr.length - 1 ;
        int id = arr.length - 1;

        int[] res = new int[arr.length];

        while(i <= j){

            if(arr[i] * arr[i] > arr[j] * arr[j]){
                res[id] = arr[i] * arr[i] ;
                i++ ;
            }
            else {
                res[id] = arr[j] * arr[j];
                j--;
            }
            id-- ;
        }

        return res;
    }
}
