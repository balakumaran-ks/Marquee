/*

Selection
Sinking / Bubble
Insertion

Merge
Quick
Heap

Radix
Shell
Dual Pivot Quick Sort

Tim


Random
Time
print
sort

char * strcpy( char *des, const char * src )

strcmp(strcpy( d1, s1), str2);
*/

import java.util.Scanner;
import java.util.Random;

class sort_sinking {
	public static int[] print(int[] arr) {
		// System.out.println("------BEGIN------");
		for (int arr_ind = 0; arr_ind < arr.length; arr_ind++)
			System.out.printf("%d ", arr[arr_ind]);
		// System.out.println("\n------ENDS ------");
		System.out.println();
		return arr;

	}

	public static void swap(int[] data, int pos1, int pos2) {
		int temp;
		temp = data[pos1];
		data[pos1] = data[pos2];
		data[pos2] = temp;
	}

	public static int[] sinking_sort(int[] data) {
		int pass;
		int data_index;
		int size;
		int temp;
		int work_last_index;

		size = data.length;
		work_last_index = size - 1; // 10
		for (pass = 0; pass < size - 1; pass++, work_last_index--) {
			// print( data );
			for (data_index = 0; data_index < work_last_index; data_index++) {
				if (data[data_index] > data[data_index + 1]) {
					temp = data[data_index];
					data[data_index] = data[data_index + 1];
					data[data_index + 1] = temp;
					// alter the flag
				}
			}
		}

		return data;
	}

	public static void main(String[] parameters) {
		Scanner kbrd = new Scanner(System.in);
		Random rnd = new Random();
		int noe;
		noe = kbrd.nextInt();
		int[] arr = new int[noe];
		int arr_ind;

		for (arr_ind = 0; arr_ind < noe; arr_ind++) {
			arr[arr_ind] = rnd.nextInt() % 89 + 10;
			if (arr[arr_ind] < 0)
				arr[arr_ind] *= -1;

		}
		// print ( arr );
		long startTime = System.currentTimeMillis();
		sinking_sort(arr);
		long stopTime = System.currentTimeMillis();
		double duration = (stopTime - startTime) / 1000.0;
		// print( arr );

		// duration info

		System.out.printf("%s Sort - size = %d , duration = %.3f\n", "Sinking", noe, duration);
		kbrd.close();

		// print ( selection_sort ( print(arr) ) );

	}
}
