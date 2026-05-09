
public class Xor {
    static int exor(int num1, int num2, int base) {
        int ex = (num1 + num2) % base;
        return ex;
    }

    static int anybase2decimal(int num, int base) {
        int res = 0;
        int mul = 1;
        while (num != 0) {
            res += (num % 10) * mul;
            mul *= base;
            num /= 10;
        }
        return res;
    }

    static int number2anyBase(int num, int base) {
        // returns a string of number converted to the given base
        if (num == 0) {
            return 0;
        }
        int res = num % base;
        num /= base;
        int power = 10;
        while (num != 0) {
            res = (num % base) * power + res;
            num /= base;
            power *= 10;
        }
        return res;
    }

    public static void main(String[] args) {
        int num = 60;
        int base = 3;
        System.out.printf("%d\n", number2anyBase(num, base)); // expected res = 1010
        System.out.printf("%d\n", anybase2decimal(2020, base)); // expected res = 60
        System.out.println(exor(num, num, base));
    }
}