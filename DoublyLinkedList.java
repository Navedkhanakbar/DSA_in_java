public class DoublyLinkedList {

    DoublyNode head;

   public DoublyNode InsertAtEnd(int data) {
       DoublyNode newdoublynode = new DoublyNode(data);

       if (head == null) {
           head = newdoublynode;
           return head;
       }

       DoublyNode current = head;
       while (current.next != null) {
           current = current.next;
       }
       current.next = newdoublynode;
       newdoublynode.prev = current;
       return head;
   }

   public void Displayforward() {
       DoublyNode current = head;
       while (current != null) {
           System.out.print(current.data+ " <-> ");
           current = current.next;
       }
       System.out.println("null");
   }

   public void DisplayBackward() {
       DoublyNode current = head;
       while (current.next != null) {
           current = current.next;
       }
       while (current != null) {
           System.out.print(current.data+ " <-> ");
           current = current.prev;
       }
       System.out.println("null");


   }

   public void dele_by_key(int key) {
       if (head == null) return;

       DoublyNode current = head;

       while (current != null && current.data != key) {
           current = current.next;
       }

       if (current == null) return;

       if (current.prev != null) {
           current.prev.next = current.next;
       }
       else {
           head = current.next;
       }

       if (current.next != null) {
           current.next.prev = current.prev;
       }

   }




    public static void main(String[] args) {

       DoublyLinkedList newdoubly = new DoublyLinkedList();

       newdoubly.InsertAtEnd(10);
       newdoubly.InsertAtEnd(20);
       newdoubly.InsertAtEnd(30);
       newdoubly.InsertAtEnd(40);

       newdoubly.Displayforward();


        newdoubly.DisplayBackward();

        newdoubly.dele_by_key(20);


        newdoubly.Displayforward();



    }
}
