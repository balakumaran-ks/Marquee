import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class SCLL {
    Node head;
    int smallest, largest;
    Node largestNode;

    SCLL() {
        head = null;
        largestNode = null;
        smallest = Integer.MAX_VALUE;
        largest = Integer.MIN_VALUE;
    }

    // add node
    void addNode(int val) {
        Node newNode = new Node(val);

        // first node
        if (head == null) {
            head = newNode;
            newNode.next = newNode;
            smallest = largest = val;
            largestNode = newNode;
            return;
        }

        // second node
        if (head.next == head) {
            head.next = newNode;
            newNode.next = head;
            head = newNode;
            if (head.data < smallest)
                smallest = head.data;
            if (head.next.data < smallest)
                smallest = head.next.data;
            if (head.data > largest) {
                largest = head.data;
                largestNode = head;
            }
            if (head.next.data > largest) {
                largest = head.next.data;
                largestNode = head.next;
            }

            return;
        }

        // if the smallest or largest
        if (val < smallest || val > largest) {
            newNode.next = largestNode.next;
            largestNode.next = newNode;
            // largestNode = newNode;
            if (val < smallest)
                smallest = val;
            else {
                largest = val;
                largestNode = newNode;
            }

            head = newNode;
            return;
        }

        // if middle node
        // Node prev = null;
        Node trav;
        for (trav = largestNode.next; trav.next != largestNode && trav.next.data < val; trav = trav.next)
            ;
        newNode.next = trav.next;
        trav.next = newNode;
        head = newNode;

    }

    // print
    void print() {
        Node trav;
        for (trav = head; trav.next != head; trav = trav.next) {
            System.out.printf("%d ", trav.data);
        }
        System.out.print(trav.data);
    }

    // print in sorted order
    void printSorted() {
        Node trav;
        for (trav = largestNode.next; trav != largestNode; trav = trav.next) {
            System.out.printf("%d ", trav.data);
        }
        System.out.print(trav.data);
    }
}

public class SortedSCLL {
    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        SCLL list = new SCLL();
        while (true) {
            int data = kbrd.nextInt();
            if (data == -1)
                break;
            list.addNode(data);
        }
        kbrd.close();
        System.out.println("-----------------------------------------");
        list.print();
        System.out.println("\n----------------------------------------");
        list.printSorted();
        System.out.println("\n-----------------------------------------");
    }
}