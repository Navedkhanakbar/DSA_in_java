public class factorial {
    public static void main(String[] args) {
        int f = fact(5);
        System.out.println(f);
    }
    public static int fact(int n) {

        if (n!=0)
            return n * fact(n-1);

        return 1;

    }
}
