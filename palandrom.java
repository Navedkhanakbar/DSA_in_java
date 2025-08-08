public class palandrom {
    public static void main(String[] args) {
        String name = "Alfi-ya";

        char[] charer = name.toCharArray();

        revchar(charer);

        for (char i: charer) {
            System.out.print(i);
        }
    }

    public static void revchar(char[] chars) {
        int start = 0;
        int end = chars.length-1;

        while (start < end) {
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;

            start++;
            end--;
        }
    }
}
