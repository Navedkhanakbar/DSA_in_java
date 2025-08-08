public class check_accend_array {
    public static void main(String[] args) {

        int [] nums = {1,2,3,4,5};

        int [] num2 = {5,4,3,2,1};

        System.out.println("this array is sorted: "+ checkorder(num2));

    }

    public static boolean checkorder(int[] arr) {
        for (int i=0;i< arr.length-1; i++) {
            if(arr[i] < arr[i+1]) {
                return true;
            }
        }
        return false;
    }
}
