package Mis;
public class FindMaxConsecutiveOnes{

    public static int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxCount = 0 ;

        for(int i = 0 ; i < nums.length ; i++){
            if (nums[i] == 1){
                count++ ;
                maxCount = Math.max(maxCount,count);
            }
            else{
                count = 0;
            }
        }
        return maxCount ;
    }

    public static void main(Strings[] args) {

        int nums[] = {1, 1, 0, 0, 1, 1, 1, 0};

        int max = findMaxConsecutiveOnes(nums) ;

        System.out.println(max);
         
    }
}