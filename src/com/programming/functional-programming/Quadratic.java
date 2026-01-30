import java.util.Scanner;

public class Quadratic {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter value of c: ");
        double c = sc.nextDouble();

        // a should not be zero for quadratic equation
        if (a == 0) {
            System.out.println("This is not a quadratic equation (a must not be 0).");
            return;
        }

        double delta = (b * b) - (4 * a * c);

        if (delta > 0) {
            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);

            System.out.println("Root 1 = " + root1);
            System.out.println("Root 2 = " + root2);
        }
        else if (delta == 0) {
            double root = -b / (2 * a);
            System.out.println("Both roots are equal: " + root);
        }
        else {
            System.out.println("Roots are imaginary (delta < 0).");
        }
    }
}
