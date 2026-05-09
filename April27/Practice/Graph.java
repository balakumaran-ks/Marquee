import java.io.File;
import java.util.Scanner;
import java.util.HashSet;
import java.util.ArrayList;

public class Graph{
    ArrayList<Node> vertices;
    Graph(File fname){
        //? read the file & get number of nodes
        try{
            Scanner fileReader = new Scanner(fname);
        }catch(Exception e){
            System.out.println("File not found : "+e);
        }
    }
}