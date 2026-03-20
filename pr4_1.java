import java.util.Scanner;

public class pr4_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Remove leading and trailing spaces
        input = input.trim();

        if (input.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            // Split string based on one or more spaces
            String[] words = input.split("\\s+");
            System.out.println("Number of words: " + words.length);
        }

        sc.close();
    }
}