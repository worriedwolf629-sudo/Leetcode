import java.util.ArrayList;

class MinStack {

    ArrayList<Integer> stack = new ArrayList<>();
    ArrayList<Integer> minStack = new ArrayList<>();
    int top = -1;
    int min = Integer.MAX_VALUE;

    public MinStack() {
    }

    public void push(int value) {
        top++;
        stack.add(value);
        min = Math.min(value, min);
        minStack.add(min);
    }

    public void pop() {
        if (top == -1) {
            return;
        }
        stack.remove(top);
        minStack.remove(top);
        top--;

        if (top == -1) {
            min = Integer.MAX_VALUE;
        } else {
            min = minStack.get(top);
        }

    }

    public int top() {
        if (top == -1) {
            return -1;
        }
        return stack.get(top);
    }

    public int getMin() {
        if (top == -1) {
            return -1;
        }
        return minStack.get(top);
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */