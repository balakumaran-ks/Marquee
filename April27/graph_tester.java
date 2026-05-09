import java.util.Scanner;
import java.io.File;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.ArrayList;

class edge
{
    String src; // source
	String des; // destination
	int wt;
	edge ( String s, String d , int w)
	{
	    src = s;
		des = d;
		wt  = w;
	}
}
class node
{
    String node_code;
	String town_name;
	int out_deg;
	int in_deg;
	node ( String node_code, String town_name )
	{
	   this.node_code = node_code;
	   this.town_name = town_name;
	   out_deg = 0;
	   in_deg = 0;
	}
}
record town_info ( String tc , String tn, String dn )
{
	
}
class graph
{
    int non ;// number of nodes 
	int noe ; // number of edges 
	String [] nodes_array; // stores all codes of nodes 
    static town_info [] tn_town_det;
	int [][] adjMatrix;
	// data for adjacency list
	ArrayList< String > [] adjList;
	private String nameGetter( String tc_para ) // town code
	{
		int ind ;
		for( ind = 0; ind < tn_town_det.length; ind++) {
			if ( tn_town_det[ind].tc().equals(tc_para) == true )
				return tn_town_det[ind].tn();
		}
			return null;
	}
	private int indexFinder ( String tc )
	{
		  int ind;
		  for( ind = 0; ind < non; ind++)
			  if( nodes_array [ ind ].equals( tc ))
				  return ind;
			  return -1;
	}
	private void makeAdjMatrix( File fname )
	{
		adjMatrix = new int [ non ] [ non ];
	   
		String line;
		String s;
		String d;
		int w;
		try{
			 Scanner fname_sc = new Scanner ( fname );
			line = fname_sc.nextLine();
			String [] words = line.split(",");
			s = words [ 0 ];
			d = words [ 1 ];
			w = Integer.parseInt( words[2]);
			
			int srcInd;
			int desInd;
			srcInd = indexFinder ( s );
			desInd = indexFinder ( d );
			adjMatrix [ srcInd ] [ desInd ] = w;
			adjMatrix [ desInd ] [ srcInd ] = w;
			while ( fname_sc.hasNextLine() )
			{
		    line = fname_sc.nextLine();
			words = line.split(",");
			s = words [ 0 ];
			d = words [ 1 ];
			w = Integer.parseInt( words[2]);
			srcInd = indexFinder ( s );
			desInd = indexFinder ( d );
			adjMatrix [ srcInd ] [ desInd ] = w;
			adjMatrix [ desInd ] [ srcInd ] = w;
			}
			
		}
		catch ( Exception exp )
		{
			
		}
		
		
		
        		
	}
	private static void fillTownData ()
	{
		File tfn = new File ("TOWN_DATA.TXT");
		int not; // number of towns 
		not = 0; 
	   try
	   {
       Scanner fileReader = new Scanner ( tfn );
	   String line = fileReader.nextLine();
	   not++;
	   while ( fileReader.hasNextLine())
	   {
//		    System.out.println( line );
		    line = fileReader.nextLine();
			not++;
	   }
	   //System.out.println( line );
	   }
	   catch( Exception exp )
	   {
	   }
	   try
	   {
       Scanner fileReader = new Scanner ( tfn );
	   tn_town_det = new town_info [ not ];
	   int town_ind;
	   String line = fileReader.nextLine();
	   System.out.printf("DEBUG : %s\n", line );
	   town_ind = 0;
	   String tc ; // town code
	   String tn ; // town name
	   String dn ; // district name 
	   String [] words = line.split(",");
	   tc = words [ 0 ];
	   tn = words [ 1 ];
	   dn = words [ 2 ];
	   tn_town_det[ town_ind ] = new town_info ( tc, tn, dn );
	   while ( fileReader.hasNextLine())
	   {
		   town_ind++;
		   line = fileReader.nextLine();
//System.out.printf("DEBUG : %s\n", line );		
		words = line.split(",");
		   tc = words [ 0 ];
		   tn = words [ 1 ];
		   dn = words [ 2 ];
		   tn_town_det[ town_ind ] = new town_info ( tc, tn, dn );
	   }
	 //  System.out.printf("town_ind = %d\n", town_ind);
	   }
	   catch( Exception exp )
	   {
	   }
	   
	   
	}
	public void adjMatrix_printer ()
	{
		//int row;
		//int col;
		System.out.printf("     ");
		for ( String ele : nodes_array )
			System.out.printf("%s  ", ele );
		for ( int row = 0; row <  non ;row ++)
		{
			System.out.println();
			System.out.printf("%s  ", nodes_array [ row ] );
			for( int col = 0 ; col < non; col ++)
			{
				System.out.printf(" %02d  ", adjMatrix [ row ] [ col ]);
			}
		}
	}
	private void makeAdjList( File fname )
	{
		adjList = new ArrayList [ non ];
		for( int nodeInd = 0; nodeInd < non; nodeInd++)
			adjList [ nodeInd ] = new ArrayList<>();
	   
		String line;
		String s;
		String d;
		int w;
		try{
			 Scanner fname_sc = new Scanner ( fname );
			line = fname_sc.nextLine();
			String [] words = line.split(",");
			s = words [ 0 ];
			d = words [ 1 ];
			w = Integer.parseInt( words[2]);
			
			int srcInd;
			int desInd;
			srcInd = indexFinder ( s );
			desInd = indexFinder ( d );
			adjList[srcInd].add( d );
			adjList[desInd].add( s );
			while ( fname_sc.hasNextLine() )
			{
		    line = fname_sc.nextLine();
			words = line.split(",");
			s = words [ 0 ];
			d = words [ 1 ];
			w = Integer.parseInt( words[2]);
			srcInd = indexFinder ( s );
			desInd = indexFinder ( d );
			adjList[srcInd].add( d );
			adjList[desInd].add( s );
			}
			
		}
		catch ( Exception exp )
		{
			
		}
		
		
		
        		
	}
	public void adjList_printer()
	{
		int srcInd;
		System.out.println("\nAdjacency List");
		for( srcInd = 0 ; srcInd < non; srcInd ++)
		{
			String tn = nameGetter( nodes_array [ srcInd ] );
			//String tn = nodes_array[ srcInd ];
			System.out.printf("%s ", tn);
			for( String ele : adjList[srcInd])
				System.out.printf(" %c %s ", 0X21e8,nameGetter(ele) );
		    System.out.println	();
		}
	}
    graph ( File fname )
	{
	    Set <String> node_set = new LinkedHashSet<>();
		try
		{
		//	System.out.println("Here");
		// Find the number of nodes  
		
			Scanner fname_sc = new Scanner ( fname );
			String s;
			String d;
			String line;
			line = fname_sc.nextLine();
			noe = 0;
			String [] words = line.split(",");
			s = words [ 0 ];
			d = words [ 1 ];
			if ( node_set.contains ( s ) == false)
			   node_set.add ( s );
			if ( node_set.contains ( d ) == false)
			   node_set.add ( d );
			   noe++;
			while ( fname_sc.hasNextLine() )
			{
				
			 line = fname_sc.nextLine();
			 noe++;
			 words = line.split(",");
			 s = words [ 0 ];
			 d = words [ 1 ];
		//	 System.out.printf( "%s %s\n", s, d );
			 if ( node_set.contains ( s ) == false)
				node_set.add ( s );
			 if ( node_set.contains ( d ) == false)
			   node_set.add ( d );
		    }
		//System.out.println("Poda");
		non = node_set.size(); // populate number of nodes 
		nodes_array = new String [ non ];
		int ind=0;
		for ( String ele : node_set )
		{
			nodes_array [ ind ] = ele;
			ind++;
		}			
        fillTownData();	
		makeAdjMatrix(fname);
		//adjMatrix_printer();
		makeAdjList(fname);
		//adjList_printer();
		}
        catch ( Exception exp )
		{
			System.out.println( exp );
		}
		
		
	}
}


class graph_tester
{
	public static void main( String [] parameters )
	{
		File grp1_file = new File( parameters[0] );
		graph gph1 = new graph ( grp1_file );
		gph1.adjList_printer();
	}
}