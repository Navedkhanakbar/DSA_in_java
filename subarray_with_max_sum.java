public class subarray_with_max_sum {
    public static void main(String[] args) {
        int[] nums = {2,4,5,7,9,1};

        int sum = maxSubarray(nums);

        System.out.println("max subarray "+sum);


    }
    public static int maxSubarray(int[] nums) {
        int maxSub = Integer.MIN_VALUE;

        //Iterate over each element treating it as the start of a subarray
        for (int i = 0;i<nums.length;i++) {
            int currentSum = 0;
            for (int j = i;j<nums.length;j++) {
                currentSum += nums[j];
                if (currentSum > maxSub) {
                    maxSub = currentSum;
                }
            }
        }
        return maxSub;
    }
}
