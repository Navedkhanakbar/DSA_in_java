public class Linkedlist {
    Node head;

    public void insert(int data) {
        Node newnode = new Node(data);
        if(head == null) {
            head = newnode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newnode;
    }

    public void traverses(){

        Node current = head;
        while (current != null) {
            System.out.print(current.data+" -> ");
            current = current.next;
        }
        System.out.println("null");

    }

    public void Display_by_key(int key) {
        if (head == null) {
            return;
        }
        if (head.data == key) {
            System.out.println("by key: "+ head.data);
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != key) {
            current = current.next;
        }

        if (current.next != null) {
            System.out.println(current.next.data+" search by key");
        }
    }

    public static void main(String[] args) {
        Linkedlist list = new Linkedlist();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);


        list.traverses();

        list.Display_by_key(20);
    }
}