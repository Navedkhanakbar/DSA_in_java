public class remove_element {
    public static void main(String[] args) {

        int[] muns = {1,2,3,4,2};

        int val = 2;

        int total = remo(muns,val);

        for (int i: muns) {
            System.out.println(i);
        }

        System.out.println(total);


    }
    public static int remo(int[] arr,int val) {
        int i = 0;
        for (int j = 0;j<arr.length;j++) {
            if (arr[j] != val) {
                arr[i] = arr[j];
                i++;
            }
        }
        return i;
    }
}
