public class reverse_an_array {
    public static void main(String[] args) {

        int[] array = {1,2,3,4,5};

        revarray(array);

        for (int arr: array) {
            System.out.println(arr);
        }



    }

    public static void revarray(int[] arr) {
        int left = 0, right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] =  temp;
            right--;
            left++;
        }



    }

}
