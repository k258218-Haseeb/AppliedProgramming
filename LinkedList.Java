class Node {
    int value;
    Node next;

    Node(int v) {
        this.value = v;
    }
}

class LinkedStack {
    private Node top;

    public void push(int value) {
        Node n = new Node(value);
        n.next = top;
        top = n;
    }

    public int pop() {
        if (isEmpty()) throw new RuntimeException("Stack Underflow");
        int v = top.value;
        top = top.next;
        return v;
    }

    public int peek() {
        if (isEmpty()) throw new RuntimeException("Stack is Empty");
        return top.value;
    }

    public boolean isEmpty() {
        return top == null;
    }

    // To print the stack contents nicely
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = top;
        sb.append("[");
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}

public class StackDemo {
    public static void main(String[] args) {
        LinkedStack st = new LinkedStack();

        st.push(10);
        System.out.println("After push 10: " + st);
        st.push(20);
        System.out.println("After push 20: " + st);
        st.push(30);
        System.out.println("After push 30: " + st);
    }
}
