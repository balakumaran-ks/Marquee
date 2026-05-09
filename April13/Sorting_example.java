import java.util.Scanner;

public class Sorting_example {
    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        DataGenerator dg = new DataGenerator();
        Timer timer = new Timer();
        int n;
        n = kbrd.nextInt();
        int[] arr = new int[] { dg.randomArray(n) };
        for (int i : arr)
            System.out.print(i + " ");
        System.out.println();
    }
}
