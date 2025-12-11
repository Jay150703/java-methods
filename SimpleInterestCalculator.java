import java.util.Scanner;


class SimpleInterestCalculator {


    public double calculateSimpleInterest(double principalAmount, double rateOfInterest, double timePeriod) {
        double simpleInterest = (principalAmount * rateOfInterest * timePeriod) / 100;
        return simpleInterest;
    }

    public static void main(String[] args) {


        SimpleInterestCalculator calculator = new SimpleInterestCalculator();
        Scanner scanner = new Scanner(System.in);


        double principalAmount;
        double rateOfInterest;
        double timePeriod;


        System.out.print("Enter Principal Amount: ");
        principalAmount = scanner.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rateOfInterest = scanner.nextDouble();

        System.out.print("Enter Time Period (in years): ");
        timePeriod = scanner.nextDouble();


        double simpleInterest = calculator.calculateSimpleInterest(principalAmount, rateOfInterest, timePeriod);


        System.out.println("\nThe Simple Interest is " + simpleInterest +
                " for Principal " + principalAmount +
                ", Rate of Interest " + rateOfInterest +
                ", and Time " + timePeriod);
    }
}
