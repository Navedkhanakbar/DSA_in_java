public class Bubble_sort {
    public static void main(String[] args) {
        int[] nums = {4,0,5,7,1,3};
        int temp = 0;


        System.out.println("before sorting");
        for (int mun: nums) {
            System.out.print(mun);
        }
        System.out.println();


        for(int i  =0;i<nums.length;i++) {
            for (int j = 0;j<nums.length-i-1;j++) {
                if (nums[j] > nums[j+1]) {
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
            System.out.println();
            for (int num: nums) {
                System.out.print(num+" ");

            }
        }

        System.out.println();
        System.out.println("After sorting");
        for (int num: nums) {
            System.out.print(num);
        }




    }
}
