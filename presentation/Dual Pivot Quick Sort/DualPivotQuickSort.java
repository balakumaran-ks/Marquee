import java.util.Arrays;
import java.util.Random;

class DualPivotQuickSort {

    /**
     * Swap two elements in the array.
     */
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * Sort the array using dual-pivot quicksort.
     */
    static void dualPivotQuickSort(int[] arr, int low, int high) {
        if (low < high) {
            int[] pivots = partition(arr, low, high);

            dualPivotQuickSort(arr, low, pivots[0] - 1);
            dualPivotQuickSort(arr, pivots[0] + 1, pivots[1] - 1);
            dualPivotQuickSort(arr, pivots[1] + 1, high);
        }
    }

    /**
     * Partition the array around two pivots and return their final indices.
     */
    static int[] partition(int[] arr, int low, int high) {
        if (arr[low] > arr[high]) {
            swap(arr, low, high);
        }

        int leftPivotValue = arr[low];
        int rightPivotValue = arr[high];
        int lessThanPivotIndex = low + 1;
        int greaterThanPivotIndex = high - 1;
        int currentIndex = low + 1;

        while (currentIndex <= greaterThanPivotIndex) {
            if (arr[currentIndex] < leftPivotValue) {
                swap(arr, currentIndex, lessThanPivotIndex);
                lessThanPivotIndex++;
            } else if (arr[currentIndex] >= rightPivotValue) {
                while (arr[greaterThanPivotIndex] > rightPivotValue && currentIndex < greaterThanPivotIndex) {
                    greaterThanPivotIndex--;
                }
                swap(arr, currentIndex, greaterThanPivotIndex);
                greaterThanPivotIndex--;

                if (arr[currentIndex] < leftPivotValue) {
                    swap(arr, currentIndex, lessThanPivotIndex);
                    lessThanPivotIndex++;
                }
            }
            currentIndex++;
        }

        lessThanPivotIndex--;
        greaterThanPivotIndex++;

        swap(arr, low, lessThanPivotIndex);
        swap(arr, high, greaterThanPivotIndex);

        return new int[] { lessThanPivotIndex, greaterThanPivotIndex };
    }

    /**
     * Driver code: create a random array, sort it, and measure execution time.
     */
    public static void main(String[] args) {
        int n = 10; // default array size
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid array size provided. Using n = 10.");
            }
        }

        Random random = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(1000); // random integers from 0 to 999
        }

        System.out.println("Unsorted array: " + Arrays.toString(arr));

        long startTime = System.nanoTime();
        dualPivotQuickSort(arr, 0, n - 1);
        long endTime = System.nanoTime();

        double time = (endTime - startTime) / 1_000_000_000.0;

        System.out.println("Sorted array: " + Arrays.toString(arr));
        System.out.printf("Execution time: %.6f seconds%n", time);
    }
}
