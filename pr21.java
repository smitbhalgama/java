import java.util.Scanner;

public class pr21 {

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int x = sc.nextInt();

        System.out.print("Enter second integer: ");
        int y = sc.nextInt();

        int result = gcd(x, y);
        System.out.println("GCD = " + result);
        sc.close();
    }
}
