import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CharCount {
    // Method to count occurrences of each character
    public static void countCharacters(String str) {
        LinkedHashMap<Character, Integer> charMap = new LinkedHashMap<>();

        for (char c : str.toCharArray()) {
            // Put character in map, increment count if already exists
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        }

        System.out.println("\nCharacter Occurrence Count:");
        System.out.println("---------------------------");
        for (Map.Entry<Character, Integer> entry : charMap.entrySet()) {
            char ch = entry.getKey();
            String display = (ch == ' ') ? "' ' (space)" : "'" + ch + "'";
            System.out.println(display + " -> " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        countCharacters(input);

        sc.close();
    }
}
