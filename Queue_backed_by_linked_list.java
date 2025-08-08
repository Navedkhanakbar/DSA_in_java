public class Queue_backed_by_linked_list {
    Node front,rear;
    public void Enqueue(int value) {
        Node newnode = new Node(value);
        if (front == null) {
            front = rear = newnode;
            return;
        }
        rear.next = newnode;
        rear = newnode;

    }

    public int Dequeue(){
        if (front == null) {
            System.out.println("queue is empty");
            return -1;
        }
        int removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    public int peek() {
        if (front == null) {
            System.out.println("queue is empty");
            return -1;
        }
        return front.data;
    }

    public void display() {
        if (front == null) {
            System.out.println("queue is empty");
            return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Queue_backed_by_linked_list q = new Queue_backed_by_linked_list();

        q.Enqueue(10);
        q.Enqueue(20);
        q.Enqueue(30);
        q.Enqueue(40);
        q.Enqueue(50);
        q.Enqueue(60);

        q.display();
    }
}
