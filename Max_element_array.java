public class Max_element_array {
    public static void main(String[] args) {
        int[] num = {19,100,20,10,50};

        int max = num[0];

        for (int i = 0; i< num.length;i++) {
            if (num[i] > max) {
                max = num[i];
            }
        }

        System.out.println("biggest element in array: "+max);

    }
}
