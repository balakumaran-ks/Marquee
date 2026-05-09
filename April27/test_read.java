import java.io.File;
import java.util.Scanner;
class test_read
{
	public static void main( String [] parameters )
	{
	   File inFile = new File("GRAPH_1.TXT");
       String town_code;
       String town_name;
       String district_name;
	   try
	   {
       Scanner fileReader = new Scanner ( inFile );
	   String line = fileReader.nextLine();
	   while ( fileReader.hasNextLine())
	   {
		    System.out.println( line );
		    line = fileReader.nextLine();
			
	   }
	   System.out.println( line );
	   }
	   catch( Exception exp )
	   {
	   }
	   
       	   
	}
}