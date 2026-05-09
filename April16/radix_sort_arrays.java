/*

Genarate a  random array

Find the largest

find the number of digits in the largest number

class

node

linked List - sll

get a digit from a number 

iweruoi

(iweruoi/10000) % 10 => e

int data [ 10 ] [ 5 ];
int * data [ 10 ];
int ** data;
 data
+----+
|    |
+----+

row 
10
+----+
|  x |
+----+
| ab |
+----+
| d  |
+----+
|    |
+----+
|    |
+----+
|    |
+----+
|    |
+----+
|    |
+----+
|    |
+----+
|    |
+----+

*/

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;




class radix_sort_arrays
{
	public static void print ( int [] arr )
	{
		for ( int arr_ind  = 0; arr_ind < arr.length; arr_ind++)
			 System.out.printf("%d ", arr [ arr_ind ] );
		 System.out.println();
	}
	public static void main( String [] parameters )
	{
		Scanner kbrd = new Scanner ( System.in );
		Random  rnd  = new Random ();
		int noe;
		noe = kbrd.nextInt();
		int largest;
		largest = Integer.MIN_VALUE;
		int [] indexHelper;
        int [] digit_occrs ;		
		int [] arr = new int [ noe ];
		int arr_ind;
		int [] working;
		int workingInd;
		for( arr_ind = 0; arr_ind < noe; arr_ind++ )
		{
		    arr [ arr_ind ] = rnd.nextInt( 1, 100000000);
			if ( arr [ arr_ind ] > largest )
				largest = arr [ arr_ind ];
		}
	//	print( arr);
		int digit;
		int power;
		power = 1;
		int ihInd=0;
		long startTime = System.currentTimeMillis();
		while ( largest > 0)
		{
			   working = new int [ noe ];
			   digit_occrs = new int [ 10 ];
			
			   for( arr_ind= 0; arr_ind < noe; arr_ind++)
			   {
				   digit = arr [ arr_ind ] / power % 10;
				   digit_occrs [ digit ]++;
			   }
               // fill the occurrences array
			   
			   // fill the index helper
			   indexHelper = new int [ 10 ];
			   indexHelper [ 0 ] = 0;
			   for(  ihInd = 1 ; ihInd < 10; ihInd++)
			   {
				   indexHelper [ ihInd ] = indexHelper [ ihInd -1]+digit_occrs[ihInd-1];
			   }
			   // process the data 
			   for( arr_ind= 0; arr_ind < noe; arr_ind++)
			   {
				   digit = arr [ arr_ind ] / power % 10;
				   working [ indexHelper[digit] ] = arr[ arr_ind ];
				   indexHelper[digit]++;
			   }
               for( arr_ind = 0; arr_ind < noe; arr_ind ++)
                    arr [ arr_ind ]  = working [ arr_ind ];	
        //arr = Arrays.copyOf( working , noe  );
       // System.arraycopy( working, 0, arr , 0 , noe );		
        //iter--;		
		largest /= 10;
		power *= 10;
		}
		long stopTime = System.currentTimeMillis();
		double duration = ( stopTime - startTime ) / 1000.0;
		
		System.out.printf("%s Sort - size = %d , duration = %.3f\n", "Radix", noe , duration );
		//print( arr);
	}
}

















