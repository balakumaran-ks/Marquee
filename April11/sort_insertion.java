/*

Selection
Sinking / Bubble
Insertion

Merge
Quick
Heap

Radix
Shell
Dual Pivot Quick Sort

Tim


Random
Time
print
sort

char * strcpy( char *des, const char * src )

strcmp(strcpy( d1, s1), str2);
*/

import java.util.Scanner;
import java.util.Random;

class sort_insertion
{
    public static int [] print ( int [] arr )
	{
	     System.out.println("------BEGIN------");
		 for( int arr_ind  = 0; arr_ind < arr.length; arr_ind++)
		     System.out.printf("%d ", arr [ arr_ind ] );
	     System.out.println("\n------ENDS ------");
		 return arr;
			 
	}
	public static void swap ( int [] data, int pos1, int pos2)
	{
	    int temp;
		temp = data [ pos1 ] ;
		data [ pos1 ] = data [ pos2 ];
		data [ pos2 ] = temp;
	}
	public static int [] insertion_sort( int [] arr  )
	{
	      // int [] arr = {10,20,30,40,50,60,70,80,90,42,99, 15,24,56,78,11,1};
		   //                                     ^
		   int temp;
		   int arr_size;
		   int unsortedInd;
		   int shifter;
		   arr_size = arr.length;
		   unsortedInd = 1;
		   while ( unsortedInd < arr_size )
		   {
			   shifter = unsortedInd ;
			   while ( shifter > 0 && arr [ shifter ] < arr [ shifter - 1 ])
			   {
				  temp = arr [ shifter ] ;
				  arr [ shifter ]  = arr [ shifter - 1 ];
				  arr [ shifter - 1] = temp;
				  shifter-=1;
			   }
			   unsortedInd +=1;
		   }
		   //print(arr);
	return arr;

	}
	
	
    public static void main( String [] parameters )
	{
	   Scanner kbrd = new Scanner ( System.in );
	   Random rnd   = new Random();
	   int noe;
	   noe = kbrd.nextInt();
	   int [] arr = new int [ noe ];
	   int arr_ind;
	  
	   for( arr_ind = 0; arr_ind < noe; arr_ind ++)
	   {
	        arr [ arr_ind ] = rnd.nextInt() % 89 + 10;
			
	   }
	 //   print( arr );
	    long startTime = System.currentTimeMillis();
		insertion_sort ( arr );
		long stopTime = System.currentTimeMillis();
		double duration = ( stopTime - startTime ) / 1000.0;
	//	print( arr );
		
		// duration info
		
		System.out.printf("%s Sort - size = %d , duration = %.3f\n", "Insertion", noe , duration );
		
		
	   //print ( selection_sort ( print(arr) ) );	
	   
	}
}











