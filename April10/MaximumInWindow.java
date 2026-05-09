import java.util.Scanner;
import java.util.Random;

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
        next = null;
        prev = null;
    }
}

class DLL {
    Node head;
    Node tail;
    int non; // ? number of nodes

    DLL() {
        head = null;
        tail = null;
        non = 0;
    }

    int size() {
        return this.non;
    }

    void add(int val) {
        Node newNode = new Node(val);

        // if no nodes present -> i.e:liked list is empty
        if (head == null) {
            head = newNode;
            tail = newNode;
            non++;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
        non++;
    }

    int peek() {
        return tail.val;
    }

    int max() {
        return head.val;
    }

    void delLast() {
        if (tail != null) {
            tail = tail.prev;
            if (tail != null) {
                tail.next = null;
            } else {
                head = null;
            }
            non--;
        }
    }

    void delFirst() {
        if (head != null) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
            non--;
        }
    }

}

class Solver {
    private void dequeueHelper(int[] arr, int k) {
        int resInd = 0;
        int resSize = arr.length - k + 1;
        int[] res = new int[resSize];
        DLL list = new DLL();

        int start = 0, end;
        // first window
        for (end = 0; end < k; end++) {
            int ele = arr[end];
            if (list.size() == 0) {
                list.add(ele);
            } else {
                if (list.peek() >= ele) {
                    list.add(ele);
                } else {
                    while (list.peek() < ele) {
                        list.delLast();
                        if (list.size() == 0)
                            break;
                    }
                    list.add(ele);
                }
            }
        }
        // storing first max
        res[resInd++] = list.max();

        // sliding the window
        for (end = k; end < arr.length; end++, start++) {
            int leaving = arr[start];
            int coming = arr[end];
            if (list.max() == leaving) {
                list.delFirst();
            }
            if (list.peek() > coming) {
                list.add(coming);
            } else {
                while (list.peek() < coming) {
                    list.delLast();
                    if (list.size() == 0)
                        break;
                }
                list.add(coming);
            }
            res[resInd++] = list.max();
        }

        System.out.println("-----------------START-----------------");
        System.out.print("[ ");
        for (int el : res) {
            System.out.printf("%d ", el);
        }
        System.out.print("]");
        System.out.println("\n-----------------E N D-----------------");
    }

    void maxInWindowUsingDequque(int[] arr, int k) {
        // arm-length
        if (k > arr.length) {
            System.out.println("Invalid window size");
            return;
        }
        if (k == 1) {
            System.out.println("-----------------START-----------------");
            System.out.print("[ ");
            for (int el : arr) {
                System.out.printf("%d ", el);
            }
            System.out.print("]");
            System.out.println("\n-----------------E N D-----------------");
        } else if (k == arr.length) {
            System.out.println("-----------------START-----------------");
            System.out.print("[ ");
            int max = -1;
            for (int el : arr) {
                if (el > max)
                    max = el;
            }
            System.out.print(max);
            System.out.print("]");
            System.out.println("\n-----------------E N D-----------------");
        } else {
            dequeueHelper(arr, k);
        }
    }

    // void maxInWindowUsing2SizeWindow(int[] arr,int k){

    // }
}

public class MaximumInWindow {
    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        Random rnd = new Random();
        Solver solve = new Solver();

        // input array size
        int arrSize = kbrd.nextInt();

        // window size
        int winSize = kbrd.nextInt();
        kbrd.close();

        // input array
        int[] arr = new int[arrSize];

        for (int iter = 0; iter < arrSize; iter++) {
            // filling the input array
            arr[iter] = rnd.nextInt(0, 51);
        }

        System.out.println("-----------------INPUT START-----------------");
        for (int el : arr)
            System.out.print(el + " ");
        System.out.println("\n-----------------INPUT E N D-----------------");

        // using dpubly linked list (dequeue implementation)
        solve.maxInWindowUsingDequque(arr, winSize);

        // using 2 window size method
        // solve.maxInWindowUsing2SizeWindow(arr,winSize);
    }
}
