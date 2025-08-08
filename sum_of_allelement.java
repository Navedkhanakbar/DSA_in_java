public class sum_of_allelement {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6};
        int sum = 0;
        for (int i: nums) {
            sum += i;
        }

        System.out.println("sum of all element in array: "+sum);
    }
}
