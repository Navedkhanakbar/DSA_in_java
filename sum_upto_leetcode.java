public class sum_upto_leetcode {
    public static void main(String[] args) {

        int[] nums = {23,43,53,88,10};
        int target = 33;

        int [] result = summon(nums,target);

        for (int i: result) {
            System.out.println(" "+i);
        }

    }

    public static int[] summon(int[] arr,int target) {
        for (int i = 0;i<arr.length;i++) {
            for (int j = i + 1;j< arr.length;j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {-1,-1};
    }
}
