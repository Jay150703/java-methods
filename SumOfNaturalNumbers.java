import java.util.Scanner;

class SumOfNaturalNumbers {


    public int findSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;   // Add each natural number
        }
        return sum;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SumOfNaturalNumbers obj = new SumOfNaturalNumbers();

        System.out.print("Enter a number (n): ");
        int n = scanner.nextInt();

        int result = obj.findSum(n);

        System.out.println("The sum of first " + n + " natural numbers is: " + result);
    }
}
