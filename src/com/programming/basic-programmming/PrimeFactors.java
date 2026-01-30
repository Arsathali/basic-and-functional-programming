import java.util.Scanner;

public class PrimeFactors {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        if (N <= 1) {
            System.out.println("Prime factorization is not defined for numbers <= 1.");
            return;
        }

        System.out.print("Prime factors: ");

        for (int i = 2; i * i <= N; i++) {
            while (N % i == 0) {
                System.out.print(i + " ");
                N = N / i;
            }
        }

        // If remaining N is a prime number > 1
        if (N > 1) {
            System.out.print(N);
        }
    }
}
