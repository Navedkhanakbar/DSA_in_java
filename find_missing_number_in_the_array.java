public class find_missing_number_in_the_array {
    public static void main(String[] args) {

        int[] arrays = {1,0,4,5,9};

        for (int num: missingval(arrays)) {
            System.out.println(num);
        }



    }

    public static int[] missingval(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int total = n*(n + 1) /2;
        for (int num: nums) sum += num;
        final int tol =  total - sum;
        for (int i = 0;i<nums.length;i++) {
            if (nums[i] == 0) {
                nums[i] = tol;
            }
        }

        return nums;

    }
 }
