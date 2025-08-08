public class liner_search {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6};
        int target = 4;

        int index = linersearch(nums,target);

        if (index != -1) {
            System.out.println("the target element is present in the array with the index number: "+index);

        }
        else {
            System.out.println("thrget element not found");
        }
    }

    public static int linersearch(int[] arr,int target) {
        for (int i = 0;i<arr.length;i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
