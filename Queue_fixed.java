public class Queue_fixed {
    int[] arr;
    int first,rear,size,capacity;

    Queue_fixed(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        first = 0;
        rear = -1;
        size = 0;
    }


    //Enqeue

    void enqueue(int value) {
        if (size == capacity) {
            System.out.println("queue is full");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;

    }

    int Dequeue() {
        if (size == 0) {
            System.out.println("queue is empty");
            return -1;
        }
        int removed = arr[first];
        first = (first + 1) % capacity;
        size--;
        return  removed;

    }

    int peek() {
        if (size == 0) {
            System.out.println("the Queue is empty");
            return -1;
        }
        return arr[first];
    }

    void display() {
        if (size == 0) {
            System.out.println("queue is empty");
        }
        System.out.println("queue: ");
        for (int i = 0;i<size;i++) {
            System.out.println(arr[(first+i)%capacity]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Queue_fixed q = new Queue_fixed(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.Dequeue();
        q.display();


    }
}
