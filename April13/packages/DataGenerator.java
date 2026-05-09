package packages;
import java.util.Random;

class DataGenerator {
    Random rnd;

    DataGenerator() {
        this.rnd = new Random();
    }

    int[] randomArray(int number_of_elements) {
        // Returns an array of positive and negative values (Random)
        int[] res = new int[number_of_elements];
        for (int i = 0; i < number_of_elements; i++)
            res[i] = rnd.nextInt();
        return res;
    }

    int[] randomArray(int number_of_elements, int end) {
        /*
         * Returns a pseudorandom, uniformly distributed int value between 0 (inclusive)
         * and the specified value (exclusive), drawn from this random number
         * generator's sequence.
         */
        int[] res = new int[number_of_elements];
        for (int i = 0; i < number_of_elements; i++)
            res[i] = rnd.nextInt(end);
        return res;
    }

    int[] randomArray(int number_of_elements, int start, int end) {
        // Returns an array of positive and negative values in the given range (Random)
        int[] res = new int[number_of_elements];
        for (int i = 0; i < number_of_elements; i++)
            res[i] = rnd.nextInt(start, end);
        return res;
    }

    int[] randomArrayPositive(int number_of_elements) {
        // Returns an array of size n with positive values only (Random)
        int[] res = new int[number_of_elements];
        for (int i = 0; i < number_of_elements; i++) {
            int data = rnd.nextInt();
            data = data > -1 ? data : -data;
            res[i] = data;
        }
        return res;
    }
}