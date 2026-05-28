
class TwoStack {
    private int[] arr;
    private int top1, top2, capacity;

    public TwoStack(int size) {
        capacity = size;
        arr = new int[capacity];
        top1 = -1;
        top2 = capacity;
    }

    // Push an element onto stack 1
    public void push1(int x) {
        if (top1 + 1 == top2) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top1] = x;
    }

    // Push an element onto stack 2
    public void push2(int x) {
        if (top1 + 1 == top2) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[--top2] = x;
    }

    // Pop an element from stack 1
    public int pop1() {
        if (top1 == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[top1--];
    }

    // Pop an element from stack 2
    public int pop2() {
        if (top2 == capacity) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[top2++];
    }

    // Peek the top element of stack 1
    public int peek1() {
        if (top1 == -1) {
            System.out.println("Stack 1 is empty");
            return -1;
        }
        return arr[top1];
    }

    // Peek the top element of stack 2
    public int peek2() {
        if (top2 == capacity) {
            System.out.println("Stack 2 is empty");
            return -1;
        }
        return arr[top2];
    }
}
