public class Dynamic_stack {
    private int[] stack;
    private int top;

    Dynamic_stack() {
        stack = new int[2];
        top = -1;
    }

    public void push(int data) {
        if (top == stack.length - 1) {
            expand();
        }
        stack[++top] = data;
    }


    private void expand() {
        int newcapacity = stack.length * 2;
        int[] newstack = new int[newcapacity];
        for (int i = 0;i<= top;i++) {
            newstack[i] = stack[i];

        }

        stack = newstack;
//        System.out.println("stack has been expanded");
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return -1;
        }
        return stack[top--];
    }

    public Boolean isEmpty() {
        return top == -1;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return -1;
        }
        return stack[top];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("stack is empty");
        }
        for (int i = 0;i<= top;i++) {
            System.out.println(stack[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Dynamic_stack dynamicStack = new Dynamic_stack();

        dynamicStack.push(10);
        dynamicStack.push(20);
        dynamicStack.push(30);
        dynamicStack.push(40);
        dynamicStack.push(50);

        dynamicStack.display();
    }
}
