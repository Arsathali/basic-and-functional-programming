public class Distance {

    public static void main(String[] args) {

        // Validate command-line arguments
        if (args.length != 2) {
            System.out.println("Please provide two integer values x and y.");
            return;
        }

        int x = Integer.parseInt(args[0]);
        int y = Integer.parseInt(args[1]);

        double distance = Math.sqrt(
                Math.pow(x, 2) + Math.pow(y, 2)
        );

        System.out.println("Euclidean distance from (" + x + ", " + y + ") to origin is: " + distance);
    }
}
