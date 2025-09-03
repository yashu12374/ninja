import java.util.HashMap;
import java.util.Scanner;

public class DuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Convert to lowercase and remove spaces for simplicity
        str = str.replaceAll("\\s", "").toLowerCase();

        HashMap<Character, Integer> charCount = new HashMap<>();

        for (char ch : str.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Duplicate characters:");
        for (char ch : charCount.keySet()) {
            if (charCount.get(ch) > 1) {
                System.out.println(ch + " → " + charCount.get(ch));
            }
        }
    }
}
