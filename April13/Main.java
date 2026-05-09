import java.util.Scanner;

class Main {

    static boolean isSqrt(double sqrt,int num){
        int sqr = (int)(sqrt*sqrt);
        int dif = num-sqr>0?num-sqr:-(num-sqr);
        return dif<100; //difference 0.01 %
    }

    public static void main(String[] args){
        Scanner kbrd = new Scanner(System.in);
        int num = kbrd.nextInt();
        num*=1000000;
        double sqrt ;
        sqrt = num/2;
        while(isSqrt(sqrt,num)==false){
            ;
        }
        kbrd.close();
    }
}