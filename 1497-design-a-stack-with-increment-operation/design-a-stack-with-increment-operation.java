class CustomStack {
    int[] stack;
    int[] increment;
    int top;
    int maxSize;
    public CustomStack(int maxSize) {
        this.maxSize = maxSize;
        stack = new int[maxSize];
        increment = new int[maxSize];
        top = -1;
    }
    public void push(int x) {
        if (top == maxSize - 1) {
            return;
        }
        top++;
        stack[top] = x;
    }
    public int pop() {
        if (top == -1) {
            return -1;
        }
        int result = stack[top] + increment[top];
        if (top > 0) {
            increment[top - 1] += increment[top];
        }
        increment[top] = 0;
        top--;
        return result;
    }
    public void increment(int k, int val) {
        int index = Math.min(k, top + 1) - 1;
        if (index >= 0) {
            increment[index] += val;
        }
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */