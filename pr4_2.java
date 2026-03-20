import java.util.Scanner;

public class pr4_2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int[] count = new int[256];  // ASCII size

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            count[ch]++;
        }

        System.out.println("Character Occurrences:");

        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                System.out.println((char) i + " : " + count[i]);
            }
        }

        sc.close();
    }
}