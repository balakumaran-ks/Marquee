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
class node 
{
    int data;
	node next;
	node ( int data )
	{
	   this.data = data;
	   next = null;
	}
	
}

class sll
{
   node first;
   node last;
   
   sll ()
   {
      first = null;
	  last  = null;
   }
   void addNode ( int data )
   {
      node nn = new node ( data );
	  if ( first == null )
	  {
	     first = nn;
		 last  = nn;
		 return;
	  }
	  last.next = nn;
	  last = nn;
   }
   void display()
   {
      node temp;
	  for( temp = first; temp != null; temp=temp.next)
	     System.out.printf("%d ", temp.data );
     // System.out.println();		 
   }
   boolean hasNext()
   {
	   return first != null ;
	   
   }
   int get()
   {
	     int giveBack;
		 giveBack = first.data;
		 first = first.next;
		 return giveBack;
		 
   }
}

class radix_sort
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
		int [] arr = new int [ noe ];
		int arr_ind;
		for( arr_ind = 0; arr_ind < noe; arr_ind++ )
		{
		    arr [ arr_ind ] = rnd.nextInt( 1, 100000000);
			if ( arr [ arr_ind ] > largest )
				largest = arr [ arr_ind ];
		}
		//print( arr);
		sll [] sll_arr = new sll[ 10 ];
		int sll_arr_ind;
		for( sll_arr_ind =0; sll_arr_ind < 10; sll_arr_ind++)
		   sll_arr [ sll_arr_ind ] = new sll();
		int digit;
		int iter;
		int power;
		iter = 4;
		power = 1;
		long startTime = System.currentTimeMillis();
		while ( largest > 0)
		{
		for( arr_ind = 0; arr_ind < noe; arr_ind ++)
		{
		   digit = ( ( arr [ arr_ind ]) / power ) % 10;
		   sll_arr[ digit].addNode ( arr [ arr_ind ] );
		}
		// collect back to arr 
		
	//	for( sll_arr_ind = 0; sll_arr_ind < 10; sll_arr_ind++)
	//	  sll_arr [ sll_arr_ind ].display();
        arr_ind  = 0;
	    for( sll_arr_ind = 0; sll_arr_ind < 10; sll_arr_ind++)
		{
			   while ( sll_arr [sll_arr_ind].hasNext() == true )
			   {
				   arr [ arr_ind ] = sll_arr[sll_arr_ind].get();
				   arr_ind++;
			   }
		}	
        //print( arr );
        iter--;		
		largest /= 10;
		power *= 10;
		}
		long stopTime = System.currentTimeMillis();
		double duration = ( stopTime - startTime ) / 1000.0;
		
		System.out.printf("%s Sort - size = %d , duration = %.3f\n", "Radix", noe , duration );
		
	}
}

















