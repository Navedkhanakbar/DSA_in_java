public class reverse_array {
    public static void main(String[] args) {
        int[] nums = {5,4,3,2,1};

        revarray(nums);

        for (int i: nums) {
            System.out.println(i);
        }

    }

    public static void revarray(int[] arr) {
        int start = 0;
        int end = arr.length-1;

         while (start < end) {
             int temp = arr[start];
             arr[start] = arr[end];
             arr[end] = temp;

             start++;
             end--;
         }

    }
}
