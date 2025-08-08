public class insert_position {
    public static void main(String[] args) {

        int[] nums = {1,2,4,5,6};
        int target = 2;

        System.out.println("this the index of the target variable and if the number is not present then this the index where it should belong: "+insert(nums,target));

    }

    public static int insert(int[] arr,int target) {
        int left = 0;
        int right = arr.length-1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if(arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1; // searching right half
            }
            else {
                right = mid - 1; // searching the left half
            }
        }
        return left;
    }
}
