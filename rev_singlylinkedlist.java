public class rev_singlylinkedlist {
    Node head;
   public Node reverse(Node head) {

       Node prev = null;
       Node current = head;

       while (current != null) {
           Node newnodenext = current.next;
           current.next = prev;
           prev = current;
           current = newnodenext;
       }
       return prev;


   }

   public void Display(Node head) {
       Node current = head;

       while (current != null) {
           System.out.print(current.data+ " -> ");
           current = current.next;
       }
       System.out.println("null");
   }

   public void append(int data) {
       Node newnode = new Node(data);
       if (head == null) {
           head = newnode;
           return;
       }
       Node current = head;
       while (current.next != null) {
           current = current.next;
       }
       current.next = newnode;
   }

    public static void main(String[] args) {
        rev_singlylinkedlist list = new rev_singlylinkedlist();

        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);
        list.append(50);


        list.Display(list.head);


        list.Display(list.reverse(list.head));



    }
}
