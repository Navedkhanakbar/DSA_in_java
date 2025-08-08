public class circularLinkedlist_singly {
    Node head = null;
    Node tail = null;

    public void Insert(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = newnode;
            tail = newnode;
            newnode.next = head;
        }
        else {
            tail.next = newnode;
            tail = newnode;
            tail.next = head;
        }
    }

    public void displaycircularlist() {
        if (head == null) return;


        Node current = head;

        do {
            System.out.print(current.data+" -> ");
            current = current.next;
        }while (current != head);
        System.out.println("(back to head)");
    }



    public void delete_by_key(int key) {
        if (head == null) return;

        // CASE: only one node
        if (head == tail && head.data == key) {
            head = null;
            tail = null;
            return;
        }
        //CASE: key on head
        if (head.data == key) {
            head = head.next;
            tail.next = head;
            return;
        }

        Node current = head;

        do {
            Node newnode = current.next;
            if (newnode.data == key) {
                current.next = newnode.next;
                if (newnode == tail) {
                    tail = current;
                }
                break;
            }
            current = current.next;
        }while (current != head);
    }


    public static void main(String[] args) {
        circularLinkedlist_singly circul = new circularLinkedlist_singly();

        circul.Insert(10);
        circul.Insert(20);
        circul.Insert(30);
        circul.Insert(40);
        circul.Insert(50);
        circul.Insert(60);


        circul.delete_by_key(20);

        circul.displaycircularlist();
    }



}
