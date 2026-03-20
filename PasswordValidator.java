import java.util.Scanner;

public class PasswordValidator {

    // Method to validate password based on rules
    public static boolean isValidPassword(String password) {
        // Rule 1: At least 8 characters
        if (password.length() < 8) {
            return false;
        }

        int digitCount = 0;

        for (char c : password.toCharArray()) {
            // Rule 2: Must consist only of letters and digits
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
            // Count digits for Rule 3
            if (Character.isDigit(c)) {
                digitCount++;
            }
        }

        // Rule 3: Must contain at least 2 digits
        return digitCount >= 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        if (isValidPassword(password)) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
            // Show reason(s) for invalid
            System.out.println("\nReason(s):");
            if (password.length() < 8)
                System.out.println("  - Password must have at least 8 characters.");
            int digits = 0;
            boolean hasInvalid = false;
            for (char c : password.toCharArray()) {
                if (!Character.isLetterOrDigit(c))
                    hasInvalid = true;
                if (Character.isDigit(c))
                    digits++;
            }
            if (hasInvalid)
                System.out.println("  - Password must contain only letters and digits (no special characters).");
            if (digits < 2)
                System.out.println("  - Password must contain at least 2 digits.");
        }

        sc.close();
    }
}
