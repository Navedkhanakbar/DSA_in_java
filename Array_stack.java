public class Array_stack {
    private int[] stack;
    private int top;
    private int capacity;

    Array_stack(int size) {
        stack = new int[size];
        capacity = size;
        top = -1;
    }

    public void push(int data) {
        if (top == capacity - 1) throw new RuntimeException("Stack overflow");
        stack[++top] = data;
    }

    public int pop() {
        if (top == -1) throw new RuntimeException("Stack overflow");
        return stack[top--];
    }

    public int peek() {
        if (top == -1) throw new RuntimeException("Stack is empty");
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;

    }

    public static void main(String[] args) {
        Array_stack arrayStack = new Array_stack(5);

        arrayStack.push(20);
        arrayStack.push(30);
        arrayStack.push(40);
        arrayStack.push(50);
        arrayStack.push(60);


//        System.out.println(arrayStack.isEmpty());


//        arrayStack.pop();
//        arrayStack.pop();
//        arrayStack.pop();
//        arrayStack.pop();
//        arrayStack.pop();
//
//        System.out.println(arrayStack.isEmpty());

        int n = 5;
        int[] a = new int[5];


        for (int i = 0;i<n;i++) {
             a[i] = arrayStack.pop();
        }

    }

}
