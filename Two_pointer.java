import java.lang.reflect.Array;
import java.util.Arrays;

public class Two_pointer {
    public static void main(String[] args) {

        int[] nums = {1,2,3,4,5,6,7,8,9};
        int target = 11;

        boolean persent = pointer(nums,target);

        System.out.println("present or not " + persent+ " is present");

    }

    public static boolean pointer(int[] nums,int target) {
        int left = 0 , right = nums.length-1;

        Arrays.sort(nums);

        while (left < right) {
            int sum = nums[left] + nums[right];
            if(sum == target) return true;
            else if (sum < target)  left++;
            else right--;
        }
        return false;
    }
}
