
class MyQueue {
    int[] s1 = new int[100];
    int[] s2 = new int[100];

    int rear = 0;
    int front = 0;

    public MyQueue() {

    }

    public void push(int x) {
        s1[rear] = x;
        rear++;
    }

    public int pop() {
        if (empty()) {
            return -1;
        }

        if (front == 0) {
            while (rear > 0) {
                s2[front] = s1[rear - 1];
                front++;
                rear--;
            }
        }

        front--;
        int x = s2[front];
        
        // Move front to the next available element
        // We use a separate pointer below instead.
        return x;
    }

    public int peek() {
        if (empty()) {
            return -1;
        }

        if (front == 0) {
            while (rear > 0) {
                s2[front] = s1[rear - 1];
                front++;
                rear--;
            }
        }

        return s2[front - 1];
    }

    public boolean empty() {
        return rear == 0 && front == 0;
    }
}
