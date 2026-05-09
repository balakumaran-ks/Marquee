import java.util.Scanner;
import java.util.Arrays;

class sieve_eratosthenes_v2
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
		
		num = 2;
		long startTime = System.currentTimeMillis();
		for( multiples = 4; multiples < n; multiples+=2)
		{
		    primes [ multiples ] = false;
			//compositeCtr++;
		}
		compositeCtr = n/2;
		int incr;
		for( num = 3; num*num < n  ; num += 2 )
		{
			if ( primes [ num ] == false )
				continue;
			incr = num<<1;
			for( multiples = num*num; multiples < n; multiples+= incr )
			{
			   if ( primes [ multiples ] == true )
			   {
				primes [ multiples ] = false;
				compositeCtr++;
				}
			}
		}
		
		int primeCtr ;
		primeCtr = n - compositeCtr;
		
		long stopTime = System.currentTimeMillis();
		double duration = ( stopTime - startTime ) / 1000.0;
		
	    System.out.printf("In the range 1 to %d , there are %d primes duration = %.3f", n, primeCtr, duration);			
	}
}