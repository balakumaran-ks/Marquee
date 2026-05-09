
// generate data randomly
import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
import java.util.Comparator;

record data(String name, String dob) {
}

class data_generator {
	private static String generateRandomName(int length) {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		StringBuilder sb = new StringBuilder();
		Random random = new Random();
		for (int i = 0; i < length; i++) {
			sb.append(chars.charAt(random.nextInt(chars.length())));
		}
		return sb.toString();
	}

	// 1980 -> 2100
	// 120
	private static String generateRandomdob() {
		int yyyy;
		int mm;
		int dd;
		int max;
		int min;
		max = 2100;
		min = 1980;
		String putTogether;
		Random rnd = new Random();
		yyyy = rnd.nextInt(max - min + 1) + min;
		mm = rnd.nextInt(11) + 1;
		dd = rnd.nextInt(27) + 1;
		String temp;
		String tempmm = String.valueOf(mm);
		if (tempmm.length() == 1) {
			temp = "0" + tempmm;
		} else
			temp = tempmm;
		String ddTemp;
		String tempdd = String.valueOf(dd);
		if (tempdd.length() == 1)
			ddTemp = "0" + tempdd;
		else
			ddTemp = tempdd;

		putTogether = ddTemp + temp + String.valueOf(yyyy);
		return putTogether;
	}

	private static int dobToComparableInt(String dob) {
		String day = dob.substring(0, 2);
		String month = dob.substring(2, 4);
		String year = dob.substring(4);
		return Integer.parseInt(year + month + day);
	}

	/*
	 * comparator interface syntax
	 * 
	 * 
	 * class MyComparator implements Comparator<Type> {
	 * public int compare(Type obj1, Type obj2) {
	 * // comparison logic
	 * }
	 * }
	 * 
	 * links : https://www.geeksforgeeks.org/java/java-comparator-interface/
	 * 
	 * link : https://www.geeksforgeeks.org/java/java-integer-compare-method/
	 */

	private static class DobComparator implements Comparator<data> {
		public int compare(data a, data b) {
			// return Integer.compare(dobToComparableInt(a.dob()),
			// dobToComparableInt(b.dob()));
			if (dobToComparableInt(a.dob()) < dobToComparableInt(b.dob()))
				return 1;
			else if (dobToComparableInt(a.dob()) > dobToComparableInt(b.dob()))
				return -1;
			return 0;
		}
	}

	public static void sort(data[] arr) {
		Arrays.sort(arr, new DobComparator());
	}

	public static void main(String[] parameters) {
		Scanner kbrd = new Scanner(System.in);
		// Random rnd = new Random();
		String tempName;
		String tempDob;
		int noe;
		noe = kbrd.nextInt();
		kbrd.close();
		data group[] = new data[noe];
		for (int iter = 0; iter < noe; iter++) {
			tempName = generateRandomName(6);
			tempDob = generateRandomdob();
			group[iter] = new data(tempName, tempDob);
		}
		sort(group);
		for (int iter = 0; iter < noe; iter++) {
			System.out.printf("%s %s\n", group[iter].name(), group[iter].dob());
		}
	}
}