public class insertion_sort {
    public static void main(String[] args) {

        int[] nums = {5,6,3,8,2,1};
                 //   0,1,2,3,4,5


        for (int i = 1;i<nums.length;i++) {
            int key = nums[i];
            int j = i -1;

            while (j>=0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j+1] = key;
            for (int n: nums) {
                System.out.print(n+" ");
            }
            System.out.println();
        }

        for (int n: nums) {
            System.out.print(n+" ");
        }




    }
}
