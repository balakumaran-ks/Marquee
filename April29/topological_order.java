import java.util.ArrayList;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

class edge {
	char v1;
	char v2;

	edge(char v1, char v2) {
		this.v1 = v1;
		this.v2 = v2;
	}
}

class vertex {
	char ver;
	int inDeg;
	int outDeg;

	vertex(char v) {
		ver = v;

	}

	void print() {
		System.out.printf("%c , inDeg = %d, outDeg = %d\n", ver, inDeg, outDeg);
	}
}

class graph {
	vertex[] vertices;
	edge[] edges;
	ArrayList<ArrayList<Character>> adjList;
	boolean[][] adjMatrix;

	private int indexFinder(char v) {
		int verInd;
		for (verInd = 0; verInd < vertices.length; verInd++)
			if (vertices[verInd].ver == v)
				return verInd;
		return -1;
	}

	private void makeAdjList() {
		int nov = vertices.length;
		int noe = edges.length;
		adjList = new ArrayList<>();
		for (int iter = 0; iter < nov; iter++)
			adjList.add(new ArrayList<>());

		for (int e_s_ind = 0; e_s_ind < noe; e_s_ind++) {
			int rowInd = indexFinder(edges[e_s_ind].v1);
			adjList.get(rowInd).add(edges[e_s_ind].v2);
		}
	}

	private void makeAdjMatrix() {
		// ! initialize the matrix
		adjMatrix = new boolean[vertices.length][vertices.length];
		int v1_ind = 0;
		int v2_ind = 0;
		// ! fill it row by row
		for (edge e : edges) {// ? edge object -> v1,v2 => vertices name
			v1_ind = indexFinder(e.v1);
			v2_ind = indexFinder(e.v2);
			adjMatrix[v1_ind][v2_ind] = true;
		}

	}

	private void printAdjMatrix() {
		System.out.print("  ");

		// ? printing vertex names
		for (vertex v : vertices) {
			System.out.printf("%c ", v.ver);
		}
		System.out.println();

		// ? printing the matrix row by row
		for (vertex v : vertices) {
			System.out.printf("%c ", v.ver);
			for (int iter = 0; iter < vertices.length; iter++) {
				char p;
				if (adjMatrix[indexFinder(v.ver)][iter] == true)
					p = 'T';
				else
					p = 'F';
				System.out.printf("%c ", p);
			}
			System.out.println();
		}

	}

	private void printAdjList() {
		int nov = vertices.length;
		int verInd;
		for (verInd = 0; verInd < nov; verInd++) {
			System.out.printf("%c ", vertices[verInd].ver);
			for (char ch : adjList.get(verInd))
				System.out.printf("-> %c ", ch);

			System.out.println();
		}
	}

	class bfs_helper {
		char ver;
		int inDeg;
		boolean visited;

		bfs_helper(char v, int inDeg) {
			ver = v;
			this.inDeg = inDeg;
			visited = false;
		}
	}

	public void topOrderBFS_adjMatrix() {
		// ? Build the arrays -> visited , array[[inDeg , outDeg]]
		boolean[] visited = new boolean[vertices.length];
		int[][] inOutDeg = new int[vertices.length][2];

		// ? Queue
		Queue<Character> queue = new LinkedList<>();

		// ? fill inDeg , outDeg
		for (int ind = 0; ind < vertices.length; ind++) {
			inOutDeg[ind][0] = vertices[ind].inDeg; // ? copying inDegree
			inOutDeg[ind][1] = vertices[ind].outDeg; // ? copying outDegree

			if (inOutDeg[ind][0] == 0) { // ? adding inital vertices with inDeg == 0
				queue.add(vertices[ind].ver);
				visited[ind] = true;
			}
		}

		char proc;
		while (queue.isEmpty() == false) {
			proc = queue.remove(); // ? taking the processing vertex
			System.out.printf("%c ", proc); // ? printing the vertex
			for (int ind = 0; ind < adjMatrix[indexFinder(proc)].length; ind++) {
				if (adjMatrix[indexFinder(proc)][ind] == true) {
					inOutDeg[ind][0]--;
					if (visited[ind] == false && inOutDeg[ind][0] == 0) {
						queue.add(vertices[ind].ver);
						visited[ind] = true;
					}
				}
			}
		}

	}

	public void topOrderBFS_adjList() {
		int non = vertices.length;
		bfs_helper[] proc = new bfs_helper[non];
		Queue<Character> que = new LinkedList<>();
		for (int iter = 0; iter < non; iter++) {
			proc[iter] = new bfs_helper(vertices[iter].ver, vertices[iter].inDeg);
			if (vertices[iter].inDeg == 0)
				que.add(vertices[iter].ver);
		}
		char proc_ver;
		while (que.isEmpty() == false) {
			proc_ver = que.remove();
			// visited updation
			proc[indexFinder(proc_ver)].visited = true;
			System.out.printf("%c ", proc_ver);
			// find all adjacent nodes and reduce
			// their inDeg by 1
			// if inDeg becomes 0 add them to que
			for (char v : adjList.get((indexFinder(proc_ver)))) {
				proc[indexFinder(v)].inDeg--;
				if (proc[indexFinder(v)].inDeg == 0)
					que.add(v);
			}

		}
	}

	private void topOrderDFS_adjMatrix_helper(boolean[] visited, int visitCtr, char ver, Stack<Character> stac) {
		int verInd;
		verInd = indexFinder(ver);
		visited[verInd] = true;
		// int connInd;
		for (int ind = 0; ind < adjMatrix[verInd].length; ind++) {
			if (adjMatrix[verInd][ind] == true) {
				// connInd = indexFinder(conn);
				if (visited[ind] == false) {
					topOrderDFS_adjMatrix_helper(visited, visitCtr + 1, vertices[ind].ver, stac);
				}
			}
		}
		stac.push(ver);
	}

	public void topOrderDFS_adjMatrix() {
		// arm length

		// environment
		boolean[] visited = new boolean[vertices.length];
		Stack<Character> stac = new Stack<>();

		// call helper
		for (vertex v : vertices) {
			// if ( visited[ indexFinder(v.ver) ] == false )
			if (v.inDeg == 0)
				topOrderDFS_adjMatrix_helper(visited, 1, v.ver, stac);
		}
		while (stac.isEmpty() == false) {
			System.out.printf("%c ", stac.pop());
		}
	}

	public void topOrderDFS_adjList() {
		// arm length

		// environment
		boolean[] visited = new boolean[vertices.length];
		Stack<Character> stac = new Stack<>();
		// call helper
		for (vertex v : vertices) {
			// if ( visited[ indexFinder(v.ver) ] == false )
			if (v.inDeg == 0)
				topOrder_helper(visited, 1, v.ver, stac);
		}
		while (stac.isEmpty() == false) {
			System.out.printf("%c ", stac.pop());
		}
	}

	private void topOrder_helper(boolean[] visited, int visitCtr, char ver, Stack<Character> stac) {
		int verInd;
		verInd = indexFinder(ver);
		visited[verInd] = true;
		int connInd;
		for (char conn : adjList.get(verInd)) {
			connInd = indexFinder(conn);
			if (visited[connInd] == false) {
				topOrder_helper(visited, visitCtr + 1, conn, stac);
			}
		}
		stac.push(ver);

	}

	public void showVertices() {
		for (vertex v : vertices)
			v.print();

	}

	graph(char[] v_s, char[][] e_s) {
		// vertices filler
		vertices = new vertex[v_s.length];
		int v_s_ind;
		for (v_s_ind = 0; v_s_ind < v_s.length; v_s_ind++) {
			vertices[v_s_ind] = new vertex(v_s[v_s_ind]);
		}
		// edges filler
		edges = new edge[e_s.length];
		int e_s_ind;
		int v1_ind;
		int v2_ind;
		for (e_s_ind = 0; e_s_ind < e_s.length; e_s_ind++) {
			edges[e_s_ind] = new edge(e_s[e_s_ind][0], e_s[e_s_ind][1]);

			v1_ind = indexFinder(e_s[e_s_ind][0]);
			vertices[v1_ind].outDeg++;
			v2_ind = indexFinder(e_s[e_s_ind][1]);
			vertices[v2_ind].inDeg++;

		}
		makeAdjList();
		// printAdjList();
		// showVertices();
		makeAdjMatrix();
		// printAdjMatrix();
	}
}

class topological_order {
	public static void main(String[] parameters) {
		// char [] v_s = {'d','g','a','h','c','e','f','i','b','j','k','l','m','o'};
		char[] v_s = { 'd', 'g', 'a', 'h', 'c', 'e', 'f', 'i', 'b' };
		char[][] e_s = {
				{ 'b', 'e' },
				{ 'c', 'h' },
				{ 'e', 'g' },
				{ 'h', 'i' },
				{ 'a', 'b' },
				{ 'c', 'f' },
				{ 'e', 'i' },
				{ 'g', 'i' },
				{ 'a', 'e' },
				{ 'd', 'g' },
				{ 'f', 'h' },
				{ 'a', 'c' },
				{ 'e', 'h' },
				{ 'b', 'd' },
				// {'o','a'},
				// {'l','o'},
				// {'l','m'},
				// {'j','b'},
				// {'j','k'},

		};
		graph gp1 = new graph(v_s, e_s);
		System.out.println();
		// gp1.topOrderDFS_adjMatrix();
		// gp1.topOrderDFS_adjList();
		// System.out.println();
		// // gp1.showVertices();
		// System.out.println();
		// gp1.topOrderBFS_adjList();
		gp1.topOrderBFS_adjMatrix();
	}
}
