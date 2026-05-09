/*
Form the graph

graph ( list of vertices, list of edges )
{
}

dijkstra's method

class

vertex, tot_wt, parent_vertex visited

src to be given by the user

print 

*/
import java.util.Scanner ;
import java.util.ArrayList;
import java.io.File;


class edge
{
   char v1;
   char v2;
   int wt;
   edge ( char v1, char v2, int wt )
   {
     this.v1  = v1;
	 this.v2  = v2;
	 this.wt  = wt;
   }
}
class vertex 
{
   char ver;
   int inDeg;
   int outDeg;
   vertex ( char v )
   {
      ver = v;
	  inDeg = 0;
	  outDeg = 0; 
   }
}
class graph
{
    class dijkstra_help
	{
	   char vert;
	   int tot_wt;
	   char parent_vertex;
	   boolean visited;
	   dijkstra_help( char vert)
	   {
	      this.vert = vert;
		  tot_wt = Integer.MAX_VALUE;
		  parent_vertex = ' ';
		  visited =  false;
	   }
	    void print()
		{
		    System.out.printf("%c : %d : %c : %s\n", vert, tot_wt, parent_vertex, visited);
		}
	}
	
    vertex [] vertices;
	ArrayList < edge > edges;
	int [][] adjMatrix;
	int non;
	int noe;
	private void makeadjMatrix ()
	{
	    adjMatrix = new int [ non ] [ non ];
		int srcInd;
		int desInd;
		for ( edge e : edges )
		{
		   srcInd = e.v1 - 65;
		   desInd = e.v2 - 65;
		   adjMatrix [ srcInd ] [ desInd ] = e.wt;
		   adjMatrix [ desInd ] [ srcInd ] = e.wt;
		} 

	}
	private int findMin ( ArrayList <dijkstra_help>  data )
	{
		 int minFinder;
		 int minVal;
		 minVal = Integer.MAX_VALUE;
		 int minIndex=-1;
		 for( minFinder = 0 ; minFinder < non; minFinder ++)
		 {
			 if ( data.get(minFinder).visited == false &&
			      data.get(minFinder).tot_wt < minVal )
				  {
				    minIndex = minFinder;
					minVal = data.get(minFinder).tot_wt;
				  }
		 }
		 return minIndex;
	}
	public void dijkstras( char start )
	{
	       ArrayList <dijkstra_help>  data = new ArrayList<>();
		   int visitedCtr;
		   int connInd;
		   int minInd;
		   for( vertex v : vertices )
		   {
		      data.add ( new dijkstra_help( v.ver ));
		   }
		   data.get( start - 65 ).tot_wt = 0;
		//   data.get( start - 65 ).visited = true;
		   visitedCtr = 1;
		   while ( visitedCtr <= non )
		   {
		       // find the min 
			   minInd = findMin ( data );
			   data.get(minInd).visited = true;
			   visitedCtr++;
			   int row;
			   row = data.get(minInd).vert - 65;
			   // find the adjacency
			   int new_tot_wt = 0;
			   for ( connInd = 0; connInd < non; connInd ++)
			   {
			      if ( adjMatrix [ row ] [ connInd ] != 0 )
				  {
				     // calculate and update
					 new_tot_wt = data.get(minInd).tot_wt + adjMatrix [row][connInd];
					 if ( new_tot_wt < data.get(connInd).tot_wt)
					 {
					     data.get(connInd).tot_wt = new_tot_wt;
						 data.get(connInd).parent_vertex = data.get(minInd).vert;
					 }
					 
				  }
			   }
		   }
		   for ( dijkstra_help d : data )
		      d.print();
	}
	graph ( char [] nodes, File fname )
	{
	  // all nodes 
	  non = nodes.length;
	  vertices = new vertex [ non ];
	  int vInd = 0;
	  for( char v : nodes )
	  {
	    vertices[ vInd++ ] = new vertex( v  );
	  }
	  // all edges 
	  try
	  {
	     edges = new ArrayList<>();
	     Scanner fileSc = new Scanner ( fname );
		 String line;
		 String [] words;
		 char v1;
		 char v2;
		 int weight;
		 while ( fileSc.hasNextLine() )
		 {
		   line = fileSc.nextLine();
		   words = line.split(",");
		   v1 =  words[0].charAt(0);
		   v2 =  words[1].charAt(0);
		   weight = Integer.parseInt( words [ 2 ] );
		   edges.add( new edge( v1, v2, weight ));
		   
		   
		 }
	  }
	  catch ( Exception exp )
	  {
	      System.out.println( "Error!!!!!!");
	  }
	  
	  
	  makeadjMatrix();
	  
	}
}



class dijkstra_tester
{
	public static void main( String [] parameters )
	{   char [] nodes ={ 'A','B','C','D','E','F','G','H','I'};
		graph gph1 = new graph ( nodes, new File ( "dijkstra_graph_2.txt"));
		gph1.dijkstras('D');
	}
}














