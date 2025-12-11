import java.util.Scanner;

class TriangularParkRun {

    public double calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        double totalDistance = 5000;
        double rounds = totalDistance / perimeter;
        return rounds;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TriangularParkRun calculator = new TriangularParkRun();


        System.out.print("Enter side 1 of the triangular park (in meters): ");
        double side1 = scanner.nextDouble();

        System.out.print("Enter side 2 of the triangular park (in meters): ");
        double side2 = scanner.nextDouble();

        System.out.print("Enter side 3 of the triangular park (in meters): ");
        double side3 = scanner.nextDouble();


        double roundsNeeded = calculator.calculateRounds(side1, side2, side3);


        System.out.println("\nThe athlete must complete " + roundsNeeded + " rounds to finish a 5 km run.");
    }
}
