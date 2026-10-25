public class CustomStack {
    protected int[] data;
    private static final int Default_size=10;
    int ptr=-1;
    public CustomStack() {
        this(Default_size);
    }
    public CustomStack(int size) {
        this.data = new int[size];
    }
    public boolean push(int item) {
        if (isFull()) {
            System.out.println("Stack is full!");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }
    public int pop() throws StackException {
        if (isEmpty()) {
            throw new StackException("Cannot pop from an empty stack!");
        }
        return data[ptr--];
    }
    public boolean isFull() {
        return ptr == data.length - 1; // pointer is at last index
    }

    public boolean isEmpty() {
        return ptr == -1; // pointer hasn't moved
    }
}
