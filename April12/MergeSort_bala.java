import java.util.Scanner;
import java.util.Random;

public class MergeSort_bala {

    public static void print(int[] arr) {
        System.out.println("-------------------------BEGIN-----------------------");
        for (int item : arr) {
            System.out.print(item + " ");
        }
        System.out.println("\n-------------------------E N D-----------------------");
    }

    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        Random rnd = new Random();
        int noe = kbrd.nextInt();
        kbrd.close();
        int[] data = new int[noe];

        // populating the input array
        for (int iter = 0; iter < noe; iter++) {
            data[iter] = rnd.nextInt();
        }

        // printing input
        print(data);

    }
}