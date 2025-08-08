public class Fixed_stack {
    private int stack[];
    private int top;
    private int capacity;

    public Fixed_stack(int size) {
        capacity = size;
        top = -1;
        stack = new int[capacity];
    }

    public void push(int data) {
        if (top == capacity -1) {
            System.out.println("stack overflow");
            return;
        }
        else {
            stack[++top] = data;
        }
    }


    public int pop() {
        if (isEmpty()) {
            System.out.println("stack underflow");
            return -1;
        }
        else {
            return stack[top--];
        }
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return -1;
        }
        else {
            return stack[top];
        }
    }

    public Boolean isEmpty() {
        return top == -1;
    }


    public void display_stack() {
        if (isEmpty()) {
            System.out.println("stack is empty");
        }
        else {
            for (int i = 0;i<=top;i++) {
                System.out.print(stack[i]+ " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Fixed_stack stack_f = new Fixed_stack(5);

        stack_f.push(10);
        stack_f.push(20);
        stack_f.push(30);
        stack_f.push(40);
        stack_f.push(50);


        int a = stack_f.pop();
        System.out.println(stack_f.isEmpty() +" "+a);

        stack_f.display_stack();
    }
}
