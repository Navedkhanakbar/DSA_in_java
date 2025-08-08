public class remove_duplicate {
    public static void main(String[] args) {

        int[] nums = {1,1,2,2,3,3};

        int k = dup(nums);

//        for (int i: nums) {
//            System.out.println(i);
//        }

        System.out.println(k);


    }
    public static int dup(int[] nums) {
        int i = 0;
        for (int j = 1;j<nums.length;j++) {
            if(nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i +1;
    }
}
