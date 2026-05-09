import java.util.HashMap;
import java.util.Scanner;

public class amicablePairs {

    // ? method to return the proper devisor sum of given number
    private static int divisorSum(int num) {
        int limit = (int) Math.sqrt(num) + 1;
        int res = 1;
        for (int divisor = 2; divisor <= limit; divisor++) {
            if (num % divisor == 0) {
                res += divisor;
                if (divisor * divisor != num && num / divisor != num)
                    res += num / divisor;
            }
        }
        return res;
    }

    // ? function to print amicable pairs under given number n
    public static void printAmicablePairs(int n) {
        // HashMap<Integer, Integer> map = new HashMap<>();
        for (int num = 100; num <= n; num++) {
            if (divisorSum(num) == divisorSum(divisorSum(num))) {
                System.out.println(num + " " + divisorSum(num));
            }
        }
    }

    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        // int n = kbrd.nextInt();
        printAmicablePairs(300);
        // System.out.println(divisorSum(284));
        kbrd.close();
    }
}
