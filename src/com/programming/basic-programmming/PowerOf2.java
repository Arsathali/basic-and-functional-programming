import java.util.Scanner;

public class PowerOf2 {

    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("Please provide the value of N.");
            return;
        }

        int N = Integer.parseInt(args[0]);

        if (N < 0 || N >= 31) {
            System.out.println("N must be in the range 0 <= N < 31");
            return;
        }

        int powOf2 = 1;

        for(int i=0; i<=N; i++){
            System.out.println("2^" + i + " = " +powOf2);
            powOf2 = powOf2*2;
        }
    }
}

