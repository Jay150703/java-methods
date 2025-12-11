import java.util.Scanner;

class TrignometricCalculator {

    public double[] calculateTrigonometricFunctions(double angle) {


        double radians = Math.toRadians(angle);

        double sineValue = Math.sin(radians);
        double cosineValue = Math.cos(radians);
        double tangentValue = Math.tan(radians);

        return new double[]{sineValue, cosineValue, tangentValue};
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TrignometricCalculator calculator = new TrignometricCalculator();


        System.out.print("Enter angle in degrees: ");
        double angle = scanner.nextDouble();

        double[] results = calculator.calculateTrigonometricFunctions(angle);
        System.out.println("\nSine   : " + results[0]);
        System.out.println("Cosine : " + results[1]);
        System.out.println("Tangent: " + results[2]);
    }
}
