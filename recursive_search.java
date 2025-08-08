public class recursive_search {
    public static void main(String[] args) {
        int[] nums = {1,2,4,5,6};
        int target = 2;


        int result = resursive(nums,target,0,nums.length-1);

        System.out.println("three belong on this index "+result);


    }

    public static int resursive(int[] nums,int target,int start,int end) {
        int index = -1;
        if (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                return resursive(nums, target,mid + 1, end);
            } else {
                return resursive(nums, target, start, mid - 1);
            }
        }
        return index;
    }
}
