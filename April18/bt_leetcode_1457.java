import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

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
				if (data[leftIndex] != -1) {
					btnn = new btNode(data[leftIndex]);
					proc.left = btnn;
					q.enq(btnn);
				}
			} else
				break;
			rightIndex = pi * 2 + 2;
			if (rightIndex < data.length) {
				if (data[rightIndex] != -1) {
					btnn = new btNode(data[rightIndex]);
					proc.right = btnn;
					q.enq(btnn);
				}
			} else
				break;
			pi++;

		}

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

	void printAllPaths() {
		// arm length
		ArrayList<Integer> path = new ArrayList<>();
		pap_helper(root, path);
	}

	void pap_helper(btNode proc, ArrayList<Integer> path) {
		// if leaf node
		path.add(proc.data);
		if (proc.left == null && proc.right == null) {
			System.out.println(path);
			path.remove(path.size() - 1);
			return;
		}
		if (proc.left != null) {
			pap_helper(proc.left, path);
		}
		if (proc.right != null) {
			pap_helper(proc.right, path);
		}
		path.remove(path.size() - 1);

	}

	private int psudoHelper(btNode node, int[] digits) {
		if (node == null)
			return 0;
		// condition check
		if (node.left == null && node.right == null) {
			int digitInd = node.data;

			// do
			digits[digitInd] = digits[digitInd] ^ 1;
			int res = 0;

			// calculate
			for (int digit : digits)
				res += digit;

			// backtrack
			digits[digitInd] = digits[digitInd] ^ 1;
			if (res <= 1)
				return 1;
			return 0;
		}
		int leftSum = 0;
		int rightSum = 0;
		if (node.left != null) {
			int digitInd = node.data;
			digits[digitInd] = digits[digitInd] ^ 1;
			leftSum = psudoHelper(node.left, digits);
			digits[digitInd] = digits[digitInd] ^ 1;
		}
		if (node.right != null) {
			int digitInd = node.data;
			digits[digitInd] = digits[digitInd] ^ 1;
			rightSum = psudoHelper(node.right, digits);
			digits[digitInd] = digits[digitInd] ^ 1;
		}
		return leftSum + rightSum;

	}

	public int psudoPaliPaths() {
		int[] digits = new int[10];
		return psudoHelper(root, digits);
	}
}

class bt_leetcode_1457 {
	public static void main(String[] parameters) {
		Scanner kbrd = new Scanner(System.in);
		Random rnd = new Random();
		int noe;
		noe = kbrd.nextInt();
		int[] data = new int[noe];
		for (int data_ind = 0; data_ind < noe; data_ind++) {
			data[data_ind] = rnd.nextInt(-1, 10);
			System.out.printf("%d ", data[data_ind]);
		}
		// for( int data_ind = 0; data_ind < noe ; data_ind++)
		// data [ data_ind ] = data_ind + 1;
		// int[] data = { 2, 3, 1, 3, -1, 1, 1 };
		bt tree1 = new bt(data);
		// print all paths
		tree1.printAllPaths();
		System.out.println();
		tree1.inOrder();
		System.out.println();
		System.out.println(tree1.psudoPaliPaths());
		kbrd.close();
	}
}