class countDigits_v1 {

    public static void findDigitOccurs(int n, int[] digits) {
        for (int num = 1; num <= n; num++) {
            int numcpy = num;
            while (numcpy != 0) {
                digits[numcpy % 10]++;
                numcpy /= 10;
            }
        }
    }

    public static void main(String[] args) {
        int[] digits = new int[10];
        findDigitOccurs(100, digits);
        for (int idx = 0; idx < 10; idx++)
            System.out.printf("%d ", digits[idx]);
    }
}