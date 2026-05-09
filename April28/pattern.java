import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);
        int input = kbrd.nextInt();
        for (int row = 0; row < input; row++, System.out.println()) {
            for (int col = 0; col < input; col++) {
                System.out.printf("%d ", Math.min(Math.min(row + 1, col + 1), Math.min(input - row, input - col)));
            }
        }
    }
}
