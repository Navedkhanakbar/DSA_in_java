public class Floyds_cycle {
    public static boolean hascycle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = head.next;


        if (hascycle(head)) {
            System.out.println("it is a cycle linked list");
        }
        else {
            System.out.println("it is not a cycle linked list");
        }
    }
}
