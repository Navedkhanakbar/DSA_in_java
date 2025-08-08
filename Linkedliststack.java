import java.util.LinkedList;

public class Linkedliststack {
    private static LinkedList<Integer> list = new LinkedList<>();


    public static void push(int data) {
        list.addFirst(data);
    }

    public static int pop() {
        return list.removeFirst();
    }

    public static int peek() {
        return list.getFirst();
    }

    public static boolean isEmpty() {
        return list.isEmpty();
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(40);
        push(50);

        System.out.println(peek());




    }
}
