package Pattern.TwoPointer;

import java.util.Arrays;

// remove duplicates
public class question2 {

    public static int[] removeDuplicates(int[] arr) {

        if (arr.length == 0) {
            return arr;
        }

        int j = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        return Arrays.copyOf(arr, j + 1);
    }

    public static void main(){

        int[] arr = {1, 1, 1, 2, 2, 3, 3, 4, 5} ;

        int[] ans = removeDuplicates(arr) ;

        System.out.println(Arrays.toString(ans));

    }
}
