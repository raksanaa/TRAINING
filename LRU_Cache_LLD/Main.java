import java.util.HashMap;
import java.util.Map;

// Node of the doubly linked list
class Node {
    int key;
    int value;
    Node prev;
    Node next;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

// LRU = Least Recently Used
class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> map;

    // Dummy nodes make insertion and deletion easier
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }

        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // Remove a node from its current position
    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert a node immediately after head (most recently used)
    private void addToHead(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    // Return the value and mark the key as recently used
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);
        removeNode(node);
        addToHead(node);

        return node.value;
    }

    // Add a new key-value pair or update an existing one
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;

            removeNode(node);
            addToHead(node);
            return;
        }

        // If full, remove the least recently used node (before tail)
        if (map.size() == capacity) {
            Node lru = tail.prev;
            removeNode(lru);
            map.remove(lru.key);
        }

        Node newNode = new Node(key, value);
        map.put(key, newNode);
        addToHead(newNode);
    }

    // Display cache from most recently used to least recently used
    public void displayCache() {
        Node current = head.next;

        System.out.print("Cache (MRU -> LRU): ");
        while (current != tail) {
            System.out.print("[" + current.key + "=" + current.value + "] ");
            current = current.next;
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);
        cache.displayCache();

        System.out.println("get(1): " + cache.get(1));
        cache.displayCache();

        cache.put(4, 40); // Key 2 is removed because it is least recently used
        cache.displayCache();

        System.out.println("get(2): " + cache.get(2)); // Not found: -1
        System.out.println("get(4): " + cache.get(4));
        cache.displayCache();
    }
}
