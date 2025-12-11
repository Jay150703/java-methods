import java.util.Scanner;


class NumberChecker {

    public int checkNumber(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        NumberChecker checker = new NumberChecker();


        System.out.print("Enter a number: ");
        int inputNumber = scanner.nextInt();

        int result = checker.checkNumber(inputNumber);

        if (result == 1) {
            System.out.println(inputNumber + " is a Positive Number.");
        } else if (result == -1) {
            System.out.println(inputNumber + " is a Negative Number.");
        } else {
            System.out.println("The number is Zero.");
        }
    }
}
