import java.util.Scanner;


class HandshakeCalculator {


    public int calculateMaximumHandshakes(int numberOfStudents) {
        int maxHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        return maxHandshakes;
    }

    public static void main(String[] args) {


        HandshakeCalculator calculator = new HandshakeCalculator();
        Scanner scanner = new Scanner(System.in);


        int numberOfStudents;


        System.out.print("Enter the number of students: ");
        numberOfStudents = scanner.nextInt();


        int result = calculator.calculateMaximumHandshakes(numberOfStudents);


        System.out.println("\nThe maximum number of handshakes possible among "
                + numberOfStudents + " students is: " + result);
    }
}
