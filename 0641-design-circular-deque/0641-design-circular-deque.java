class MyCircularDeque {
    int front = -1;
    int rear = -1;
    int MAX = 0;
    int[] arr;

    public MyCircularDeque(int k) {

        MAX = k;
        arr = new int[MAX];
        front = -1;
        rear = -1;
    }

    public boolean insertFront(int value) {
        //0 max 
        if (front == -1 && rear == -1) {
            front = 0;
            rear = 0;
            arr[front] = value;
            return true;
        } else if (front == (rear + 1) % MAX) {
            return false;
        } else {
            front = (front - 1 + MAX) % MAX;
            arr[front] = value;
            return true;
        }

    }

    public boolean insertLast(int value) {
        if (front == -1 && rear == -1) {
            front = 0;
            rear = 0;
            arr[front] = value;
            return true;
        } else if (front == (rear + 1) % MAX) {
            return false;
        } else {
            rear = (rear + 1) % MAX;
            arr[rear] = value;
            return true;
        }
    }

    public boolean deleteFront() {
        if (front == -1 && rear == -1) {
            return false;
        } else if (front == rear) {
            front = -1;
            rear = -1;
            return true;
        } else {
            front = (front + 1) % MAX;
            return true;
        }

    }

    public boolean deleteLast() {
        if (front == -1 && rear == -1) {
            return false;
        } else if (front == rear) {
            front = -1;
            rear = -1;
            return true;
        } else {
            rear = (rear - 1 + MAX) % MAX;
            return true;
        }
    }

    public int getFront() {
        if (front == -1 && rear == -1) {
            return -1;
        } else {
            return arr[front];
        }

    }

    public int getRear() {
        if (front == -1 && rear == -1) {
            return -1;
        } else {
            return arr[rear];
        }

    }

    public boolean isEmpty() {
        if (front == -1 && rear == -1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFull() {
        if (front == (rear + 1) % MAX) {
            return true;
        } else {
            return false;
        }
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */