public class merge_sort {
    public static void main(String[] args) {

        int[] nums = {20,50,39,55,63,10,45};

        for(int n: nums) {
            System.out.print(n+" ");
        }
        System.out.println();
        mergesort(nums,0,nums.length-1);
        System.out.println("After sorting");

        for (int n: nums) {
            System.out.print(n+" ");
        }


    }

    public static void mergesort(int[] arr,int l,int r) {
        if (l<r) {

            int mid = (l + r) / 2;

            mergesort(arr, l, mid);
            mergesort(arr, mid + 1, r);

            merge(arr, l, mid, r);

        }


    }

    public static void merge(int[] arr,int l,int mid,int r) {

        int n1 =  mid - l + 1;
        int n2 = r - mid;


        int larr[] = new int[n1];
        int rarr[] = new int[n2];

        for (int x = 0;x<n1;x++) {
            larr[x] = arr[x+l];
        }

        for (int x = 0;x<n2;x++) {
            rarr[x] = arr[mid +1+x];
        }

        int i = 0;
        int j = 0;
        int k = l;

        while (i<n1 && j<n2) {
            if (larr[i] < rarr[j]) {
                arr[k] = larr[i];
                i++;
            }
            else {
                arr[k] = rarr[j];
                j++;
            }
            k++;
        }

        while (i<n1) {
            arr[k] = larr[i];
            i++;
            k++;
        }

        while (j<n2) {
            arr[k] = rarr[j];
            j++;
            k++;
        }






    }
}
