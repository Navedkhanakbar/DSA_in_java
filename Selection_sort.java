public class Selection_sort {
    public static void main(String[] args) {
        int[] nums = {4,2,3,6,9,1};
        int minnnum = -1;
        int temp = 0;
        int len = nums.length;


        for(int i = 0;i<len-1;i++) {
            minnnum = i;
            for (int j = i +1;j<len;j++) {
             if(nums[minnnum] > nums[j]) {
                 minnnum = j;
             }
            }
            temp = nums[minnnum];
            nums[minnnum] = nums[i];
            nums[i] = temp;
            System.out.println();
//            for (int n: nums) {
//                System.out.print(n+" ");
//            }
        }

        for(int i: nums) {
            System.out.println(i);
        }
    }
}
