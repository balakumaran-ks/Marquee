

import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

class edge
{
   int v1;
   int v2;
   int wt;
   edge ( int v1, int v2 , int w)
   {
      this.v1 = v1;
	  this.v2 = v2;
	  wt = w ;
   }
}

class node
{
   int vertexNum;
   int inDeg;
   int outDeg;
   node ( int vnum )
   {
      vertexNum = vnum;
   }
}
class graph_directed
{
	int non;
	int noe;
	ArrayList< edge > edges ;
	int [][] adjMatrix;
	private void makeAdjMatrix ()
	{
		int vert1;
		int vert2;
		adjMatrix = new int [ non ] [ non ];
		for ( edge e : edges )
		{
			vert1  = e.v1;
			vert2  = e.v2;
            adjMatrix [ vert1 - 1 ]  [ vert2 - 1 ] = e.wt;			
		}
	}
	private void printAdjMatrix ()
	{
		int row;
		System.out.printf("     ");
		for( row = 1; row <= non; row ++)
		    System.out.printf(" %02d  ", row );
		System.out.println();
		for( row = 0;row < non; row++, System.out.println())
		{
			  System.out.printf(" %02d ", row+1 ); 
			  for( int col = 0; col < non; col ++)
			  {
				  System.out.printf("  %02d ", adjMatrix[ row ] [ col ] );
			  }
		}
	}
	graph_directed ( String fileName)
	{
		try
		{
			int maxNode;
		File fname =  new File ( fileName );
		Scanner fileSc = new Scanner ( fname );
        String line;
		String [] words;
		edges = new ArrayList<>();
		maxNode  = 0;
		int vert1;
		int vert2;
		noe = 0;
		int wt;
		while ( fileSc.hasNextLine() )
		{
	//		System.out.println("Here");
			line = fileSc.nextLine();
			words = line.split(",");
			 vert1 = Integer.parseInt ( words [ 0 ] );
			 vert2 = Integer.parseInt ( words [ 1 ] );
			 wt    = Integer.parseInt ( words [ 2 ] );
			maxNode = Math.max( maxNode, vert1);
			maxNode = Math.max( maxNode, vert2);
			
			
			edges.add( new edge( vert1, vert2,wt));
			noe++;
			
		}
		non = maxNode;
		// make adjMatrix
		   makeAdjMatrix();
		   printAdjMatrix();
		   
		}
		catch(Exception exp )
		{
			System.out.println( exp );
			exp.printStackTrace() ;
		}
	}
	
}


class directed_graph_tester 
{
	public static void main( String [] parameters )
	{
		graph_directed gph_dir1  = new graph_directed ( parameters[ 0 ] );
		
	}
}