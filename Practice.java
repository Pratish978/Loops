import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of total inputs:");
        int n = sc.nextInt();

        int evenSum = 0;
        int oddSum = 0;

        while (n > 0) {
            int currNum = sc.nextInt();

            if (currNum % 2 == 0) {
                evenSum += currNum;
            } else {
                oddSum += currNum;
            }

            n--;
        }
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }
}
