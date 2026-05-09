// package Armstrong;

import java.util.Scanner;

public class armStrongNumber_v2 {

    // ? to tell if the given number is ArmStrong number
    public static boolean isArmstrong(int num) {
        int num_cpy = num;
        int res = 0;
        int power = String.valueOf(num).length();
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
        kbrd.close();
        long startTime = System.currentTimeMillis();
        for (int num = 1; num <= limit; num++) {
            if (isArmstrong(num))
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
 * Time taken for 10000 intputs : 0.003 seconds
 * Time taken for 100000 intputs : 0.018 seconds
 * Time taken for 1000000 intputs : 0.154 seconds
 * Time taken for 10000000 intputs : 1.488 seconds
 * Time taken for 100000000 intputs : 17.289 seconds
 */