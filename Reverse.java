public class Reverse {
    public static void main(String[] args) {

        int n = 234567;

        while (n > 0) {
            int ladtDigit = n % 10;
            System.out.print(ladtDigit);
            n = n / 10;
        }
        System.out.println();
    }
}