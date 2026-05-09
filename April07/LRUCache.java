//Leetcode 146

import java.util.*;

class Node {
    int key, val;
    Node prev;
    Node next;

    Node(int key, int val) {
        this.key = key;
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

class DLL {// doubly linked list class
    Node head, tail;

    DLL() {
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    // adding after head
    Node add(int key, int val) {
        Node newNode = new Node(key, val);
        newNode.next = head.next;
        head.next.prev = newNode;
        head.next = newNode;
        newNode.prev = head;
        return newNode;
    }

    void add(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
    }

    // delete the last used node
    Node del() {
        Node temp = tail.prev;
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
        return temp;
    }

    void del(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // using the cache -> take the used node and place it after head
    void use(Node node) {
        this.del(node);
        this.add(node);
    }

    // update
    void update(Node node, int val) {
        node.val = val;
        this.use(node);
    }
}

class Cache {
    int capacity;
    Map<Integer, Node> map = new HashMap<>();
    DLL list = new DLL();

    public Cache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!map.containsKey(key))
            return -1;
        Node node = map.get(key);
        list.use(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            list.update(node, value);
            return;
        }
        if (map.size() == capacity) {
            Node lru = list.del();
            map.remove(lru.key);
        }
        Node newNode = list.add(key, value);
        map.put(key, newNode);
    }
}

public class LRUCache {
    public static void main(String[] args) {
        Cache cache = new Cache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // returns 1
        cache.put(3, 3); // evicts key 2
        System.out.println(cache.get(2)); // returns -1 (not found)
        cache.put(4, 4); // evicts key 1
        System.out.println(cache.get(1)); // returns -1 (not found)
        System.out.println(cache.get(3)); // returns 3
        System.out.println(cache.get(4)); // returns 4

    }
}
