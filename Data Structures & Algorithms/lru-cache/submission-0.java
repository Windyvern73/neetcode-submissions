class LRUCache {
    HashMap<Integer, Node> map;
    Node head;
    Node tail;
    int capacity;
    int size;

    private class Node {
        int value;
        int key;
        Node prev;
        Node next;

        public Node(int key, int value) {
            this.value = value;
            this.key = key;
            this.prev = null;
            this.next = null;
        }
    }

    private void remove(Node n) {
        Node prev = n.prev;
        Node next = n.next;
        prev.next = next;
        next.prev = prev;
    }
    private void add(Node n) {
        n.prev = tail.prev;
        tail.prev.next = n;
        tail.prev = n;
        n.next = tail;
    }

    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        this.capacity = capacity;
        this.size = 0;
        this.head.next = tail;
        this.tail.prev = head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)) {
            Node n = map.get(key);
            remove(n);
            add(n);
            return n.value;  
        }
        return -1;
    }
    
    public void put(int key, int value) {
        Node update = new Node(key, value);
        if(size < capacity) {
            Node n = map.put(key, update);
            if(n == null) {
                //added, not updated
                add(update);
                size++;
            }
            else {
                //updated
                remove(n);
                add(update);
            }
            //can't update, have to add
        }
        else {
            if(map.containsKey(key)) {
                Node n = map.put(key, update);
                remove(n);
                add(update);
            }
            else {
                Node n = map.remove(head.next.key);
                remove(n);
                map.put(key, update);
                add(update);
            }
        }
    }
}
