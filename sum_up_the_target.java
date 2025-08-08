public class sum_up_the_target {
    public static void main(String[] args) {

    int[] nums = {1,5,4,3,5};
    int target = 10;

    int[] result = sum_up(nums,target);

    for (int i: result) {
        System.out.println(i);
    }


    }
    public static int[] sum_up(int[] sum,int target) {
        int max =  sum[0];

        for (int i = 0;i<sum.length;i++) {
            for (int j = 0 + i;j<sum.length;j++) {
                if ((sum[j] + max) == target){
                    return new int[]{i,j};
                }
                else {
                    max = sum[i];
                }
            }
        }
        return new int[] {-1,-1};
    }
}
