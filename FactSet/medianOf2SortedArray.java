package FactSet;

public class medianOf2SortedArray {

    public static void main(String[] args){
        int arr1[] = {1, 3, 5} ;
        int arr2[] = {2, 4, 6} ;

        System.out.println(median(arr1, arr2));
    }

    public static double median(int[] arr1, int[] arr2){

        int i =0 ;
        int j = 0 ;
        int n = arr1.length ;

        int prev = 0 ;
        int curr = 0 ;

        for( int k = 0 ; k < n ; k++){
            prev = curr ;

            if( i < n &&  arr1[i] < arr2[j] ){
                curr = arr1[i] ;
                i++;
            }
            else{
                curr = arr2[i] ;
                j++ ;
            }
        }
        System.out.println(prev + curr);
        return (prev + curr) / 2.0 ;
    }
}
