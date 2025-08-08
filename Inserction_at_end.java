public class Inserction_at_end {
    public static void main(String[] args) {

        Node head = null;

        head = InsertAtend(head,10);
        head = InsertAtend(head,20);
        head = InsertAtend(head,30);

        traverses(head);
    }

    static Node InsertAtend(Node head,int data) {
        Node newnode = new Node(data);
        if (head == null) return newnode;

        Node current = head;
        while (current.next != null) current = current.next;
        current.next = newnode;
        return head;
    }

    static void traverses(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data+ " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
