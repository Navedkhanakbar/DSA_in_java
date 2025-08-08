public class traversal {
    public static void main(String[] args) {
        String[] names = {"Alfi ya","Naved","Hammad","Atif"};


        for (int i = 0;i<names.length;i++) {
            System.out.println("names: "+names[i]);
        }

        for (String s: names) {
            System.out.println("names :"+s);
        }
    }
}
