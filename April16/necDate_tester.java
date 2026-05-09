class necDate
{
     int days_gone; // from  1 1 1970
	 private boolean  isLeap ( int yr )
	 {
	     if ( ( (yr % 4 == 0) && ( yr % 100 !=0) ) ||
 		 ( yr % 400 == 0) )
		    return true;
			
			return false;
	 }
	 necDate ( int dd , int mm, int yyyy )
	 {
	    // add days thru years
		days_gone = 0;
		int year;
		for( year = 1970; year < yyyy ; year ++)
		{
		  days_gone += 365;
		  if ( isLeap ( year ) )
		  {
		     days_gone++;
		  }
		}
		// look up table
		int [] days_gone_as_months = 
		{0,0,31,59,90,120,151,181,212,243,273,304,334};
		days_gone+=days_gone_as_months[ mm ];
		if ( isLeap ( yyyy ) && mm > 2 )
		   days_gone++;
		// add days as days
		days_gone+=dd;
	 }
	 void print()
	 {
	    System.out.printf("%d\n", days_gone );
	 }
	 necDate add ( int nod )
	 {
		 necDate temp = new necDate(1,1,1970);
		 temp.days_gone = days_gone + nod;
		 return temp;
	 }
}


class necDate_tester
{
	public static void main( String [] parameters )
	{
		necDate toDay = new necDate ( 16,4,2026);
		toDay.print();
		necDate laterDate;
		laterDate = toDay.add( 10000 );
		// laterDate = add ( toDay, 10000);
		
        laterDate.print();		
	}
}