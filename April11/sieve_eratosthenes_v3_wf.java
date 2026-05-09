import java.util.Scanner;
import java.util.Arrays;

class sieve_eratosthenes_v3_wf
{
	public static void main( String [] parameters )
	{
		Scanner kbrd = new Scanner ( System.in );
		int n;
		int compositeCtr;
		n  = kbrd.nextInt();
		boolean [] primes = new boolean [ n + 1 ];
		Arrays.fill ( primes, true );
		primes [ 0 ]  = false;
		primes [ 1 ]  = false;
		compositeCtr = 2;
		int num;
		int multiples;
		int incr;
		
		num = 2;
		long startTime = System.currentTimeMillis();
		for( multiples = 4; multiples < n; multiples+=2)
		{
		   {
		    primes [ multiples ] = false;
		   }
		}
		compositeCtr = n/2;
		/*for( multiples = 9; multiples < n; multiples+=6)
		{
		   if ( primes [ multiples ] == true )
		   {
		    primes [ multiples ] = false;
			compositeCtr++;
		   }
		}
		for( multiples = 25; multiples < n; multiples+=10)
		{
		   if ( primes [ multiples ] == true )
		   {
		    primes [ multiples ] = false;
			compositeCtr++;
		   }
		}
		*/
		for ( num = 3; num < 8; num+=2)
		{
			incr = num << 1;
			for( multiples = num*num; multiples < n; multiples+=incr)
			{
			   if ( primes [ multiples ] == true )
			   {
				primes [ multiples ] = false;
				compositeCtr++;
			   }
			}
		}
		int [] pc = { 7,11,13,17,19,23,29,31};
		int pc_ind;
		
		pc_ind  = 0;
		while ( pc[pc_ind]*pc[pc_ind]<n)
		{
			if ( primes[ pc[pc_ind] ] == true)
			{
					incr = pc[pc_ind]<<1;
					for( multiples = pc[pc_ind]*pc[pc_ind] ; multiples < n ; multiples+=incr)
					{
					   if ( primes [ multiples ] == true )
					   {
						primes [ multiples ] = false;
						compositeCtr++;
					   }		
					}
			}
	//	if ( multiples > pc[pc_ind] * pc[pc_ind] ) break;
		pc[pc_ind]+=30;
		pc_ind++;
		if(pc_ind==8)
		   pc_ind=0;
		}   
		int primeCtr ;
		primeCtr = n - compositeCtr;
		long stopTime = System.currentTimeMillis();
		double duration = ( stopTime - startTime ) / 1000.0;		
	    System.out.printf("In the range 1 to %d , there are %d primes duration = %.3f", n, primeCtr, duration);			
	}
}