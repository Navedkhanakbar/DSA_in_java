public class CircularLinkedlist_cycle {
    DoublyNode head = null;
    DoublyNode tail = null;


    // Insert at end

    public void insert(int data) {
        DoublyNode newnode = new DoublyNode(data);
        if (head == null) {
            head = tail = newnode;
            head.prev = head.next = head;
        }
        else {
            tail.next = newnode;
            newnode.prev = tail;
            newnode.next = head;
            head.prev = newnode;
            tail = newnode;

        }
    }

    public void displayforword() {
        if (head == null) return;

        DoublyNode current = head;

        do {
            System.out.print(current.data+" <-> ");
            current = current.next;
        }while (current != head);
        System.out.println("(head)");
    }

    public void Displaybackword() {
        if (tail == null) return;

        DoublyNode current = tail;
        do {
            System.out.print(current.data+" <-> ");
            current = current.prev;

        }while (current != tail);
        System.out.println("(tail)");
    }

    public void del_by_key(int key) {
        if (head == null) return;

        DoublyNode current = head;

        if (head == tail && head.data == key) {
            head = tail = null;
            return;
        }

        do {
            if (current.data == key) {
                if (current==head) {
                    head = head.next;
                    head.prev = tail;
                    tail.next = head;
                } else if (current==tail) {
                    tail = tail.prev;
                    tail.next = head;
                    head.prev = tail;
                }
                else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                return;
            }
            current = current.next;
        }while (current != head);
    }


    public static void main(String[] args) {
        CircularLinkedlist_cycle newcycle = new CircularLinkedlist_cycle();

        newcycle.insert(10);
        newcycle.insert(20);
        newcycle.insert(30);
        newcycle.insert(40);
        newcycle.insert(50);

        newcycle.del_by_key(30);

        newcycle.displayforword();

        newcycle.Displaybackword();
    }

}
