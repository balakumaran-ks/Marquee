// package Armstrong;

import java.util.Scanner;

public class armStrongNumber_v1 {

    // ? to tell if the given number is ArmStrong number
    public static boolean isArmstrong(int num) {
        int num_cpy = num;
        int res = 0;
        int power = String.valueOf(num).length(); //0-9 10-99 100-999 
        while (num_cpy != 0) {
            res += (int) Math.pow(num_cpy % 10, power); //lookup table ->static
            num_cpy /= 10;
        }
        return num == res;
    }

    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        int limit = kbrd.nextInt();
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
 * 10 -> Time taken for 10 intputs : 0.0 seconds
 * Time taken for 100 intputs : 0.0 seconds
 * Time taken for 1000 intputs : 0.0 seconds
 * Time taken for 10000 intputs : 0.002 seconds
 * Time taken for 100000 intputs : 0.016 seconds
 * Time taken for 1000000 intputs : 0.14 seconds
 * Time taken for 10000000 intputs : 1.58 seconds
 * Time taken for 100000000 intputs : 17.545 seconds
 */