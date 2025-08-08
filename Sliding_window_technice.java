public class Sliding_window_technice {
    public static void main(String[] args) {

        int[] nums = {2,5,6,7,8,5,0};

        int maxsum = side(nums,3);

        System.out.println("max sum of the subarray "+ maxsum);




    }

    public static int side(int[] nums,int k) {
        int max , sum = 0;

        for (int i = 0;i<k;i++) {
            sum += nums[i];
        }
        max = sum;
        for (int i = k;i<nums.length;i++) {
            sum += nums[i] - nums[i - k];
            max = Math.max(max,sum);
        }
        return max;
    }
}
