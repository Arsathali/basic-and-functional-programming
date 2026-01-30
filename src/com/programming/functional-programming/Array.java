import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Array {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns");
        int row = sc.nextInt();
        int col = sc.nextInt();

        System.out.println("Enter integer Elements");
        int arr[][] = read2DInt(sc,row,col);

        System.out.println("2D Integer Array:");
        printInt2D(arr);

    }


    // Print Integer 2D Array
    public static void printInt2D(int[][] arr) {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        for (int[] row : arr) {
            for (int val : row) {
                pw.print(val + " ");
            }
            pw.println();
        }
        pw.flush();
    }

    // Print Double 2D Array
    public static void printDouble2D(double[][] arr) {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        for (double[] row : arr) {
            for (double val : row) {
                pw.print(val + " ");
            }
            pw.println();
        }
        pw.flush();
    }

    // Print Boolean 2D Array
    public static void printBoolean2D(boolean[][] arr) {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        for (boolean[] row : arr) {
            for (boolean val : row) {
                pw.print(val + " ");
            }
            pw.println();
        }
        pw.flush();
    }

    public static int[][] read2DInt(Scanner sc, int n, int m){
        int[][] arr = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        return arr;
    }

    //boolean
    public static boolean[][] read2DBoolean(Scanner sc, int n, int m){
        boolean[][] arr = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextBoolean();
            }
        }
        return arr;
    }

    //double
    public static double[][] read2DDouble(Scanner sc, int n, int m){
        double[][] arr = new double[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextDouble();
            }
        }
        return arr;
    }
}
