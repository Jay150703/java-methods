import java.util.Scanner;

class ChocolateDistributor {

    // Method to find quotient and remainder
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;    // Chocolates each child gets
        int remainder = number % divisor;   // Remaining chocolates
        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // a. Get user input
        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = scanner.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = scanner.nextInt();

        // Call the method
        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);

        int remainingChocolates = result[0];
        int chocolatesEachGets = result[1];

        // Output
        System.out.println("\nEach child gets: " + chocolatesEachGets + " chocolates");
        System.out.println("Remaining chocolates: " + remainingChocolates);
    }
}
