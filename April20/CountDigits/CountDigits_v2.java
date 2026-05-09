
public class CountDigits_v2 {

    // ? printing the results
    private static void print(int[] digits) {
        for (int ind = 0; ind < 10; ind++) {
            System.out.println(ind + " -> " + digits[ind]);
        }
    }

    // ? counting the digits in the given place
    private static int countDigitAtPlace(int n, int digit, int place) {
        int higher;
        int current;
        int lower;

        higher = n / (place * 10);
        current = (n / place) % 10;
        lower = n % place;

        if (digit == 0) {
            // leading zeros
            if (higher == 0)
                return 0;
            if (current > 0)
                return higher * place + place;
            if (current == 0)
                return (higher - 1) * place + lower + 1;
            return (higher - 1) * place;
        }

        if (current > digit)
            return (higher + 1) * place;
        if (current == digit)
            return higher * place + lower + 1;
        return higher * place;
    }

    // ? count digit
    private static int countDigits(int n, int digit) {
        int total = 0;

        for (int place = 1; place <= n; place *= 10) {
            total += countDigitAtPlace(n, digit, place);
        }

        return total;
    }

    // ? wrapper function
    private static void solve(int n) {
        int[] counts = new int[10];
        long startTime = System.currentTimeMillis();
        for (int digit = 0; digit < 10; digit++) {
            counts[digit] = countDigits(n, digit);
        }
        long stopTime = System.currentTimeMillis();
        double duration = (stopTime - startTime) / 1000.0;
        print(counts);
        System.out.println(n + " inputs -> " + duration);
    }

    public static void main(String[] args) {
        for (int n = 10; n <= 100000000; n *= 10)
            solve(n);
    }
}

/*
 * 10 inputs -> 0.0
 * 100 inputs -> 0.0
 * 1000 inputs -> 0.0
 * 10000 inputs -> 0.0
 * 100000 inputs -> 0.0
 * 1000000 inputs -> 0.0
 * 10000000 inputs -> 0.0
 * 100000000 inputs -> 0.0
 */