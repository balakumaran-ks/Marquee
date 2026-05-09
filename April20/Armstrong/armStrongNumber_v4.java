// package Armstrong;

import java.util.Scanner;

public class armStrongNumber_v4 {

    static int[][] digitPowers = {
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 1, 1, 1, 1, 1, 1, 1, 1, 1 },
            { 2, 4, 8, 16, 32, 64, 128, 256, 512 },
            { 3, 9, 27, 81, 243, 729, 2187, 6561, 19683 },
            { 4, 16, 64, 256, 1024, 4096, 16384, 65536, 262144 },
            { 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125 },
            { 6, 36, 216, 1296, 7776, 46656, 279936, 1679616, 10077696 },
            { 7, 49, 343, 2401, 16807, 117649, 823543, 5764801, 40353607 },
            { 8, 64, 512, 4096, 32768, 262144, 2097152, 16777216, 134217728 },
            { 9, 81, 729, 6561, 59049, 531441, 4782969, 43046721, 387420489 }
    };

    // ? to tell if the given number is ArmStrong number
    public static boolean isArmstrong(int num, int power) {
        int num_cpy = num;
        int res = 0;
        while (num_cpy != 0) {
            res += digitPowers[num_cpy % 10][power - 1];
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
 * Time taken for 10000 intputs : 0.0 seconds
 * Time taken for 100000 intputs : 0.003 seconds
 * Time taken for 1000000 intputs : 0.013 seconds
 * Time taken for 10000000 intputs : 0.115 seconds
 * Time taken for 100000000 intputs : 1.314 seconds
 */