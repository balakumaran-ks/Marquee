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
	private int alIndexFinder ( ArrayList< ArrayList<Character>> k, char v )
	{
		int returnIndex;
		returnIndex = 0;
		for( ArrayList <Character> al : k )
		{
			if ( al != null )
			{
				for ( char alv : al )
				{
					if ( alv == v )
						return returnIndex;
				}
			}
			returnIndex++;
		}
		return -1;
	}
	public void kruskal()
	{
		  // sort the edges
		  // copy the edges 
		  
		  edge [] copy_edges = new edge [ noe ];
          int edgeInd;
		  edgeInd = 0; 
		  for ( edge e : edges )
		  {
			  copy_edges [ edgeInd ++ ] = new edge ( e );
		  }
        //  printEdges();	
		for( edge e : edges )
		{
			e.print();
		}
          Arrays.sort ( copy_edges );
		  System.out.println("After Sorting");
		for( edge e : copy_edges )
		{
			e.print();
		}
		  
        //  printEdges();	
		// minimum spanning tree algo 
		
		ArrayList < ArrayList < Character > > krus = new ArrayList<>();
		for( int iter = 0 ; iter < non; iter++)
		{
			krus.add ( new ArrayList < Character> ());
		}
		for ( vertex v : vertices )
		{
			int addAt = indexFinder( v.vert);
			krus.get( addAt).add( v.vert);
		}
		int selectedEdges;
		selectedEdges = 0;
		
		System.out.println("Selected Edges");
		for( edge e : copy_edges )
		{
			int sind = alIndexFinder( krus, e.src_ver );
			int dind = alIndexFinder( krus, e.des_ver );
			if ( sind == dind )
			{
				continue;
			}
			e.print();
			if ( krus.get( sind ).size() < krus.get(dind).size() )
			{
				krus.get(dind).addAll( krus.get(sind));
				krus.set( sind, null );
			}
			else
			{
				krus.get(sind).addAll( krus.get(dind));
				krus.set( dind, null );

			}
			selectedEdges++;
			if ( selectedEdges == (non-1))
				break;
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
			
			
			
		} // try ends here
		catch ( Exception exp)
		{
		   System.out.println( exp );
		}
		
		
		
		
	}
	
	
	
	
	
}


class kruskal_tester
{
	public static void main( String [] parameters )
	{
		graph gph1 = new graph ( "GRAPH_1_KRUSKALS.TXT");
		gph1.kruskal();
		//gph1.printVertices();
	}
}








