// package Armstrong;

import java.util.Scanner;

public class armStrongNumber_v3 {

    // ? to tell if the given number is ArmStrong number
    public static boolean isArmstrong(int num, int power) {
        int num_cpy = num;
        int res = 0;
        while (num_cpy != 0) {
            res += (int) Math.pow(num_cpy % 10, power);
            if (res > num)
                return false;
            num_cpy /= 10;
        }
        return num == res;
    }

    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        int limit = kbrd.nextInt();
        int digitCount = 1;
        int digitLimit = 10;
        kbrd.close();
        long startTime = System.currentTimeMillis();
        for (int num = 1; num <= limit; num++) {
            if (num == digitLimit) {
                digitCount++;
                digitLimit *= 10;
            }
            if (isArmstrong(num, digitCount))
                ;
        }
        long endTime = System.currentTimeMillis();
        double duration = (endTime - startTime) / 1000.0;
        System.out.println("Time taken for " + limit + " intputs : " + duration + " seconds");
    }
}

/*
 * time taken for different number of inputs
 * 
 * Time taken for 10 intputs : 0.0 seconds
 * Time taken for 100 intputs : 0.0 seconds
 * Time taken for 1000 intputs : 0.0 seconds
 * Time taken for 10000 intputs : 0.001 seconds
 * Time taken for 100000 intputs : 0.014 seconds
 * Time taken for 1000000 intputs : 0.139 seconds
 * Time taken for 10000000 intputs : 1.628 seconds
 * Time taken for 100000000 intputs : 17.052 seconds
 */