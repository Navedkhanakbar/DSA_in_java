public class move_zero_to_end {
    public static void main(String[] args) {
        int[] arrays = {0,1,0,3,12};

        moveZero(arrays);

        for (int ar: arrays) {
            System.out.println(ar);
        }

    }

    public static void moveZero(int[] arr) {
        int index = 0;

        for (int ar: arr) {
            if (ar != 0) arr[index++] = ar;
        }

        while (index < arr.length) arr[index++] = 0;

    }
}
