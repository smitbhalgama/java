import java.util.Scanner;

public class pr3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a single letter: ");
        char ch = sc.next().toLowerCase().charAt(0);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("The character is a Vowel.");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("The character is a Consonant.");
        } else {
            System.out.println("Invalid input.");
        }sc.close();

    }
}
