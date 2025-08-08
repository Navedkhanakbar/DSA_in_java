public class Merge_sorted_list {
    public Node Merge(Node l1,Node l2) {
        Node dummy = new Node(-1);
        Node tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.data < l2.data){
                tail.next = l1;
                l1 = l1.next;
            }
            else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }


    public void Display(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data+ " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head1 = new Node(1);
        head1.next = new Node(3);
        head1.next.next = new Node(5);


        Node head2 = new Node(2);
        head2.next = new Node(4);
        head2.next.next = new Node(6);

        Merge_sorted_list merge = new Merge_sorted_list();

        Node sortedmergedlsit = merge.Merge(head1,head2);

        merge.Display(sortedmergedlsit);

    }
}
