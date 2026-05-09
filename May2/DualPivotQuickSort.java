/*
*Algorithm:
    1.determine the left and right pivots (0 , n-1)
    2.swap the left and right pivots if (lp>rp)
    3.initialize three pointers
        *low => p1+1
        *high=> p2-1
        *curr=>p1+1
*/

import java.util.Scanner;
import java.util.Random;

public class DualPivotQuickSort {
    public static int[] print(int[] arr) {
        System.out.println("------BEGIN------");
        for (int arr_ind = 0; arr_ind < arr.length; arr_ind++)
            System.out.printf("%d ", arr[arr_ind]);
        System.out.println("\n------ENDS ------");
        return arr;

    }

    public static void swap(int[] data, int pos1, int pos2) {
        int temp;
        temp = data[pos1];
        data[pos1] = data[pos2];
        data[pos2] = temp;
    }

    public static void dpqs(int[] data) {
        // ! arm length

        // !environment

        // ! helper call
        dpqs_helper(data, 0, data.length - 1);
    }

    private static void dpqs_helper(int[] data, int si, int li) {
        // ! base case
        if (si >= li) {
            return;
        }
        int sp, lp, sc, lc, curr;
        // ?sp -> small pivot
        // ?lp -> large pivot
        // ?sc -> small collector
        // ?lc -> large collector
        // ?curr -> processing index

        sp = si;
        lp = li;
        sc = sp + 1;
        lc = lp - 1;
        curr = sc;

        if (data[sp] > data[lp])
            swap(data, sp, lp);

        // ? traversing
        while (curr <= lc) {
            if (data[curr] < data[sp]) {
                swap(data, curr, sc);
                sc++;
                curr++;
            } else if (data[curr] > data[lp]) {
                swap(data, curr, lc);
                lc--;
            } else {
                curr++;
            }
        }

        // ?inserting pivot
        swap(data, sp, sc - 1);
        swap(data, lp, lc + 1);
        dpqs_helper(data, si, sc - 2);// ? partition 1 (sc-1 => small pivot)
        dpqs_helper(data, sc, lc);// ? partition 2 (sc-1 => small pivot || lc+1 => large pivot)
        dpqs_helper(data, lc + 2, li);// ? partition 3 (lc+1 => large pivot)
    }

    public static void main(String[] parameters) {
        Scanner kbrd = new Scanner(System.in);
        Random rnd = new Random();
        int noe;
        noe = kbrd.nextInt();
        kbrd.close();
        int[] arr = new int[noe];
        int arr_ind;
        for (arr_ind = 0; arr_ind < noe; arr_ind++) {
            // arr[arr_ind] = rnd.nextInt() % 89 + 10;
            arr[arr_ind] = rnd.nextInt(noe);

        }
        // print(arr);
        long startTime = System.currentTimeMillis();
        dpqs(arr);
        long stopTime = System.currentTimeMillis();
        double duration = (stopTime - startTime) / 1000.0;
        // print(arr);

        // duration info

        System.out.printf("%s Sort - size = %d , duration = %.3f\n", "Dual Pivot Quick Sort", noe, duration);

        // print ( selection_sort ( print(arr) ) );

    }
}

/*
 * 
 * 
 * main
 * 
 * 12 90 56 78 23 89 34 36 20 10
 * 
 * 
 * ms
 * 12 90 56 78 23 89 34 36 20 10
 * 
 * ms_h
 * arr fi li
 * 12 90 56 78 23 89 34 36 20 10, 0, 9
 * 
 * 
 * 
 * 
 * 
 * 11 12 13 14 15 16 17 18 19 20
 * 12 90 56 78 23 89 34 36 20 10
 * 
 * 
 * wb1 11
 * we1 15
 * we2 20
 * 
 * sa1_ind 0 1 2 3 4 5
 * 
 * 0 1 2 3 4 5
 * 12 90 56 78 23 89
 * 12 90 56 78 23 89 34 36 20 10
 * 
 * mid
 * 
 * 
 * 
 * 
 * 
 * 
 */