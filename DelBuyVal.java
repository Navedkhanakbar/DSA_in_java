public class DelBuyVal {
    public static void main(String[] args) {


        Node head = new Node(10);

        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        traveses(head);

        DeleteByvalue(head,20);

        traveses(head);



    }
    static Node DeleteByvalue(Node head, int data) {
        if (head == null) return null;
        if (head.data ==  data) return head.next;

        Node current = head;

        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next != null) current.next = current.next.next;
        return head;
    }

    static void traveses(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+ " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
