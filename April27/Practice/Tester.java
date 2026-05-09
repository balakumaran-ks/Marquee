import java.io.File;
import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        try{
        File fname = new File("graph1.txt");
        Graph graph1 = new Graph(fname);
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
