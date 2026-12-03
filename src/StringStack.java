public class StringStack {
    private String[] arrayStack;
    private String top = "";
    private int maxSize = 0, counter = -1;
    StringStack(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else {
            this.maxSize = maxSize;
            this.arrayStack = new String[maxSize];
        }
    }

    public void push(String value) {
        if (isFull()) {
            throw new IllegalStateException("Stack is full");
        } else {
            counter++;
            arrayStack[counter] = value;
        }
    }

    public void pop() {
    if (isEmpty()) {
        throw new IllegalStateException("Stack is empty");
    }
    else {
        this.counter--;
        top = arrayStack[counter];
    }
    }
    public void top () {
        if (isEmpty()) {
            System.out.println(-1);
        }
        else {
            this.top = arrayStack[counter];
            System.out.println(top);
        }
    }
        public boolean isEmpty() {
        if (counter == -1) {
            return true;
        }
        else {
            return false;
        }
}
    public boolean isFull() {
        if (counter + 1 == maxSize) {
            return true;
        }
        else {
            return false;
        }
    }
    public int maxSize() {
        return this.maxSize;
    }
    public int size() {
        return this.counter + 1;
    }
    public void clear() {
        for (int i = size(); i > 0; i--) {
            arrayStack[i] = "";
        }
        counter = -1;
    }
    public void elements() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        else {
            for (int i = counter; i >= 0; i--) {
                System.out.print(arrayStack[i] + " ");
            }
            System.out.print('\n');
        }
    }
    
}

