class MyHashMap {

    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    Node head;

    public MyHashMap() {
        head = null;

    }

    public void put(int key, int value) {

        Node temp = new Node(key, value);
        Node mover = head;
        if (head == null) {
            head = temp;
            return;
        }
        if (head.key == key) {
            head.value = value;
            return;
        }

        while (mover.next != null) {
            mover = mover.next;

            if (mover.key == key) {
                mover.value = value;
                return;
            }
        }
        mover.next = temp;

    }

    public int get(int key) {
        Node mover = head;
        if (head == null) {
            return -1;
        }
        if (head.key == key) {
            return head.value;
        }
        while (mover.next != null) {
            mover = mover.next;

            if (mover.key == key) {

                return mover.value;
            }
        }
        return -1;
    }

    public void remove(int key) {
        Node mover = head;
        if (head == null) {
            return;
        }
        if (head.key == key) {
            head = head.next;
            return;
        }
        // 10 20 30 40 
        while (mover.next != null) {

            if (mover.next.key == key) {
                mover.next = mover.next.next;
                return;
            }
            mover = mover.next;
        }
        return;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */