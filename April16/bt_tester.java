
/*

Queue
   qnode
   queue
BinaryTree
   btNode
   bt 
tester
*/
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

class qnode {
	btNode waiting;
	qnode q_next;

	qnode(btNode wait) {
		waiting = wait;
		q_next = null;
	}
}

class queue {
	qnode first;
	qnode last;

	queue() {
		first = null;
		last = null;
	}

	void enq(btNode keep) {
		qnode qnn = new qnode(keep);
		if (first == null) {
			first = qnn;
			last = qnn;
		} else {
			last.q_next = qnn;
			last = qnn;
		}
	}

	btNode deq() {
		btNode giveBack = first.waiting;
		first = first.q_next;
		if (first == null)
			last = null;
		return giveBack;
	}

}

class btNode {
	int data;
	btNode left;
	btNode right;

	btNode(int val) {
		data = val;
		left = null;
		right = null;
	}
}

class bt {
	btNode root;

	bt(int[] data) {
		// code
		queue q = new queue();
		int data_ind;
		int pi;
		pi = 0;
		btNode btnn = new btNode(data[0]);
		btNode proc;
		root = btnn;
		q.enq(btnn);
		int leftIndex;
		int rightIndex;
		while (true) {
			proc = q.deq();
			leftIndex = pi * 2 + 1;
			if (leftIndex < data.length) {
				btnn = new btNode(data[leftIndex]);
				proc.left = btnn;
				q.enq(btnn);
			} else
				break;
			rightIndex = pi * 2 + 2;
			if (rightIndex < data.length) {
				btnn = new btNode(data[rightIndex]);
				proc.right = btnn;
				q.enq(btnn);
			} else
				break;
			pi++;

		}

	}

	void isSemHelper(btNode proc, ArrayList<Integer> list) {
		if (proc == null)
			return;
		isSemHelper(proc.left, list);
		// System.out.printf("%d ", proc.data);
		list.add(proc.data);
		isSemHelper(proc.right, list);
	}

	private boolean isPalindrome(ArrayList<Integer> list) {
		StringBuilder sb = new StringBuilder();
		for (Integer el : list)
			sb.append((int) el);
		StringBuilder sb_rev = new StringBuilder(sb);
		sb_rev.reverse();
		return sb.toString().equals(sb_rev.toString());
	}

	boolean isSymetric() {
		ArrayList<Integer> list = new ArrayList<>();
		isSemHelper(root, list);
		return isPalindrome(list);
	}

	void inOrder() {
		inOrder_helper(root);
	}

	void inOrder_helper(btNode proc) {
		if (proc == null)
			return;
		inOrder_helper(proc.left);
		System.out.printf("%d ", proc.data);
		inOrder_helper(proc.right);
	}

}

class bt_tester {
	public static void main(String[] parameters) {
		Scanner kbrd = new Scanner(System.in);
		Random rnd = new Random();
		int noe;
		noe = kbrd.nextInt();
		// int [] data = new int [ noe ];
		// for( int data_ind = 0; data_ind < noe ; data_ind++)
		// data [ data_ind ] = rnd.nextInt(10,100);
		int[] data = { 5, 3, 3, 2, 4, 4, 2 ,1};
		// data[data_ind] = data_ind+1;
		bt tree1 = new bt(data);
		tree1.inOrder();
		if (tree1.isSymetric()) {
			System.out.println("\nSymetric");
		} else {
			System.out.println("\nNot symetric");
		}
	}
}