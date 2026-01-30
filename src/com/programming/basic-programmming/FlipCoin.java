import java.util.Scanner;

public class FlipCoin {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of times to flip the coin: ");
        int n = sc.nextInt();

        // Ensure positive integer
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        int headsCount = 0;
        int tailsCount = 0;

        for (int i = 1; i <= n; i++) {
            double randomValue = Math.random(); // value between 0.0 and 1.0

            if (randomValue < 0.5) {
                tailsCount++;
            } else {
                headsCount++;
            }
        }

        double headsPercentage = (headsCount * 100.0) / n;
        double tailsPercentage = (tailsCount * 100.0) / n;

        System.out.println("Heads Percentage: " + headsPercentage + "%");
        System.out.println("Tails Percentage: " + tailsPercentage + "%");
    }
}
