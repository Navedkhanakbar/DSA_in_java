public class Kadanes_Algorithm {

    public static int maxsubarray(int[] nums) {
        int current = nums[0];
        int maxsofar = nums[0];
        for (int i = 1;i<nums.length;i++) {
            current = Math.max(nums[i],current + nums[i]);
            maxsofar = Math.max(maxsofar,current);
        }
        return maxsofar;
    }

    public static void main(String[] args) {
        int[] nums = {1,-4,2,-1,3,6,7,-2};
        int maxsum = maxsubarray(nums);
        System.out.println("maxsum: "+maxsum);
    }
}
