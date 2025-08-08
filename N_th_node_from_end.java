public class N_th_node_from_end {
    public static Node arraytolist(int[] arr) {
        Node Dummy = new Node(0);
        Node current = Dummy;
        for (int i: arr) {
            current.next = new Node(i);
            current = current.next;
        }
        return Dummy.next;
    }

    public static void Display(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data+ " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static Node Nth_node(Node head,int n) {
        Node Dummynode = new Node(0);
        Dummynode.next = head;
        Node fast = Dummynode,slow = Dummynode;

        for (int i = 0;i<=n;i++) {
            if (fast == null) return head;
            fast = fast.next;
        }

        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return Dummynode.next;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        Node head = arraytolist(nums);

        System.out.println("original");
        Display(head);

        Node Nth_num = Nth_node(head,2);
        System.out.println("After removing nth number");
        Display(Nth_num);
    }
}
