/*

READ THE FILE

FIND THE NUMBER OF NODES AND NUMBER OF EDGES

STORE ALL THE NODES 

MAKE A ARRAY LIST OF SET FOR EACH NODE 
walk on vertices 
for every vertex , create a set() and add that vertex 
A -> set ( 'A' )


SORT THE EDGES

APPLY THE KRUSKAL ALGORITHM

*/

import java.io.File;
import java.util.Scanner;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Arrays;
import java.util.ArrayList;

class edge implements Comparable< edge > 
{
   char src_ver;
   char des_ver;
   int weight;
   
   edge ( char s, char d, int w )
   {
     src_ver = s;
	 des_ver = d;
	 weight  = w;
   }
   edge ( edge e )
   {
	   src_ver = e.src_ver;
	   des_ver = e.des_ver;
	   weight  = e.weight;
   }
   @Override
    public int compareTo(edge other) {
        return Integer.compare(this.weight, other.weight);
    }
	void print()
	{
		System.out.printf("src = %c : des = %c : weight = %02d\n",src_ver, des_ver, weight);
	}
}

class vertex
{
   char vert;
   int inDeg;
   int outDeg;
   vertex ( char v )
   {
      vert = v;
	  inDeg = 0;
	  outDeg = 0;
   }
}



class graph
{
    vertex [] vertices;
	edge [] edges;
	int non;
	int noe;
	static int colorCtr;
	ArrayList < ArrayList < Character > > adjList;
	private int indexFinder ( char v )
	{
		int vertInd;
		for( vertInd = 0 ; vertInd < non; vertInd++)
			if ( vertices[vertInd].vert == v )
				return vertInd;
		return -1;	
	}
	public void printVertices()
	{
		for (vertex v : vertices )
		{ 
	       System.out.printf("%c ", v.vert);
		}
	}
	void findColorCombi ( String colrs )
	{
	     // arm length
		 
		 // set an environment
		 int numOfColors = colrs.length();
		 int [] color_of_nodes = new int [ non ];
		 for( int iter = 0; iter < non ; iter ++ )
		 {
		    color_of_nodes [ iter ] = -1;
		 }
		 char [] colorsArray = colrs.toCharArray();
		 // call the helper 
		 colorCtr = 0;
		 solve ( color_of_nodes, colorsArray , numOfColors, 'A' );
	}
	private boolean isSafe ( int [] color_of_nodes, char currVer, int colorIndex )
	{
		int currVerIndex;
		currVerIndex = indexFinder ( currVer );
		for( char v  : adjList.get( currVerIndex ) )
		{
			int vIndex = indexFinder ( v );
			if ( color_of_nodes [ vIndex ]  == colorIndex ) 
				 return false;
		}
		return true;
	}
	
	private void solve ( int [] color_of_nodes,char [] colorsArray, int noc, char currVer )
	{
	   // enumerate all choices
	   // values from colorsArray are my choices 
	   
	   // loop onr by one and check constraint
	   // no adjacent node should use that color 
	      // update color array
		  // solve further
		  //   choose one of the adjacent node 
		  //        whom ????? uncolored
		  // all colored
		  
		  int  colorInd;
		  int currVerIndex;
		  for( colorInd = 0; colorInd < noc; colorInd++)
		  {
		      // how to choose
			  // all adjacent node check 
			  currVerIndex = indexFinder ( currVer );
			  if ( isSafe(color_of_nodes, currVer, colorInd) == true )
			  {
			     color_of_nodes [ currVerIndex ]  = colorInd;
			//	 System.out.printf("%c %d : ", currVer, colorInd );
				 colorCtr++;
				 if ( colorCtr == non )
				 {
					 for ( int iter=0 ; iter < non; iter++)
					 {
						  System.out.printf("%c:%d ", vertices[iter].vert, color_of_nodes[iter]);
					 }
					 System.out.println();
				 }
				 for ( char v : adjList.get(currVerIndex))
				 {
				    if ( color_of_nodes [ indexFinder(v) ] == - 1 )
					    solve (color_of_nodes, colorsArray, noc, v );
				 }
			 color_of_nodes [ currVerIndex ] = -1;
			 colorCtr--;
			  }


		  }
		  
		  
		  
		  
		  
	}
	private void makeAdjList()
	{
	    adjList = new ArrayList<>();
		int nodeInd ;
		for( nodeInd =0; nodeInd < non ; nodeInd++)
		{
		    adjList.add( new ArrayList< Character > () );
		}
	
		for ( edge e : edges )
		{
		    int srcInd = indexFinder ( e.src_ver );
			int desInd = indexFinder ( e.des_ver );
			adjList.get(srcInd).add( e.des_ver );
			adjList.get(desInd).add( e.src_ver );
		}
	}
	graph ( String fileName )
	{
	    try
		{
			File graphFile = new File ( fileName );
			Scanner fileSc = new Scanner ( graphFile );
			// find the number of nodes and edges 
			Set < Character > nodeStore = new LinkedHashSet<>();
			
			String line;
			String [] words ;
			char v1;
			char v2;
			int wt;
			non = 0;
			noe = 0;
			while ( fileSc.hasNextLine() )
			{
				line = fileSc.nextLine();
				words = line.split(",");
				v1 = words[0].charAt(0);
				v2 = words[1].charAt(0);
				wt = Integer.parseInt ( words [ 2 ] );
				nodeStore.add( v1 );
				nodeStore.add( v2 );
				noe++;
			}
			non = nodeStore.size();
			edges = new edge[ noe ];
			vertices = new vertex [ non ];
			fileSc = new Scanner ( graphFile );
			int nodeInd;
			nodeInd = 0;
			for( Character v : nodeStore )
			{
			   vertices[ nodeInd++ ] = new vertex( v );
			}
			fileSc = new Scanner ( graphFile ) ;
			int edgeInd;
			edgeInd = 0;
			while ( fileSc.hasNextLine() )
			{
				line = fileSc.nextLine();
				words = line.split(",");
				v1 = words[0].charAt(0);
				v2 = words[1].charAt(0);
				wt = Integer.parseInt ( words [ 2 ] );
				edges [ edgeInd++ ] = new edge ( v1, v2, wt );
			}
			makeAdjList();
			
			
		} // try ends here
		catch ( Exception exp)
		{
		   System.out.println( exp );
		}
		
		
		
		
	}
	
	
	
	
	
}


class graph_coloring_tester
{
	public static void main( String [] parameters )
	{
		graph gph1 = new graph ( "GRAPH_1_KRUSKALS.TXT");
		gph1.findColorCombi("RGB");
		//gph1.printVertices();
	}
}








