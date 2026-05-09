
public class CountDigits_v1 {

    // ? printing the results
    private static void print(int[] digits) {
        for (int ind = 0; ind < 10; ind++) {
            System.out.println(ind + " -> " + digits[ind]);
        }
    }

    // ? helper method
    private static void helper(int n, int[] digits) {
        for (int num = 1; num <= n; num++) {
            int num_cpy = num;
            while (num_cpy != 0) {
                digits[num_cpy % 10]++;
                num_cpy /= 10;
            }
        }
    }

    // ? wrapper funtion
    public static void count(int n) {
        // arm-length

        // environment
        int[] digits = new int[10];

        // long startTime = System.currentTimeMillis();

        // helper call
        helper(n, digits);
        print(digits);
        // long stopTime = System.currentTimeMillis();
        // double duration = (stopTime - startTime) / 1000.0;
        // System.out.println(n + " inputs -> " + duration);
    }

    public static void main(String[] args) {
        int n = 156;
        // while (n != 1000000000) {
        // count(n);
        // n *= 10;
        // }
        count(n);
    }
}

/*
 * 10 inputs -> 0.0
 * 100 inputs -> 0.0
 * 1000 inputs -> 0.0
 * 10000 inputs -> 0.001
 * 100000 inputs -> 0.003
 * 1000000 inputs -> 0.01
 * 10000000 inputs -> 0.093
 * 100000000 inputs -> 1.077
 */