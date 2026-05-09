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

class sort_merge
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
	public static int [] merge_sort( int [] data )
	{
	   // arm length 
	   
	   // set an environment 
	   
	   
	   // call the helper recursive
	   
	   merge_sort_helper ( data, 0, data.length-1);
	   return data;
	}
	
	private static void merge_sort_helper ( int [] data, int fi, int li )
	{
	   if ( fi >= li ) 
	      return;
	   // find the mid
	   int noe;
	   int half;
	   int mid;
	   noe = li - fi + 1;
	   half = noe / 2;
	   mid = fi + half - 1;
	   // partition
	   merge_sort_helper( data , fi, mid);
	   merge_sort_helper( data , mid+1, li );
	   data_merger ( data, fi, mid, li );
	   // merging 
	}
	private static void data_merger ( int data[], int w1b, int w1e, int w2e)
	{
	    int subArr1_size;
		int subArr2_size;
		subArr1_size = w1e - w1b + 1;
		subArr2_size = w2e - w1e;
		int [] subArr1 = new int [ subArr1_size ] ;
		int [] subArr2 = new int [ subArr2_size ] ;
        int arr [] = new int [ subArr1_size + subArr2_size ];
		int arr_ind;

        // copy subArrays		
		int sa1_ind;
		for( sa1_ind = 0 ; sa1_ind < subArr1_size ; sa1_ind ++)
		    subArr1 [ sa1_ind ]  = data [ w1b + sa1_ind ];
			
		int sa2_ind;
		for( sa2_ind = 0 ; sa2_ind < subArr2_size ; sa2_ind ++)
		    subArr2 [ sa2_ind ]  = data [ w1e + 1 + sa2_ind ];
			
		arr_ind = 0;
		sa1_ind = 0;
		sa2_ind = 0;
		while ( sa1_ind < subArr1_size && sa2_ind < subArr2_size )
		{
			if ( subArr1 [ sa1_ind ] <= subArr2 [ sa2_ind ] )
			{
				arr [ arr_ind ] = subArr1 [ sa1_ind ] ;
				sa1_ind++;
			}
			else
			{
				arr [ arr_ind ] = subArr2 [ sa2_ind ];
				sa2_ind++;
			}
			arr_ind++;
		}
		while ( sa1_ind < subArr1_size )
		{
				arr [ arr_ind ] = subArr1 [ sa1_ind ] ;
				sa1_ind++;
				arr_ind++;
		}
		while ( sa2_ind < subArr2_size )
		{
				arr [ arr_ind ] = subArr2 [ sa2_ind ] ;
				sa2_ind++;
				arr_ind++;
		}
		for( arr_ind = 0; arr_ind < arr.length; arr_ind ++ )
		   data [ w1b + arr_ind ]  = arr [ arr_ind ];
		
		
	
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
	   //  print ( arr );
	    long startTime = System.currentTimeMillis();
		merge_sort ( arr );
		long stopTime = System.currentTimeMillis();
		double duration = ( stopTime - startTime ) / 1000.0;
	//	 print( arr );
		
		// duration info
		
		System.out.printf("%s Sort - size = %d , duration = %.3f\n", "Merge", noe , duration );
		
		
	   //print ( selection_sort ( print(arr) ) );	
	   
	}
}











/*


main 

12 90 56 78 23 89 34 36 20 10


ms 
12 90 56 78 23 89 34 36 20 10

ms_h
        arr                    fi li 
12 90 56 78 23 89 34 36 20 10, 0, 9





11 12 13 14 15 16 17 18 19 20
12 90 56 78 23 89 34 36 20 10


wb1 11
we1 15
we2 20

sa1_ind 0 1 2 3 4 5

0  1  2  3  4  5
12 90 56 78 23 89
12 90 56 78 23 89 34 36 20 10

mid 






*/