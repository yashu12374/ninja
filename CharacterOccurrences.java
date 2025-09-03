import java.util.HashMap;
import java.util.Scanner;

public class CharacterOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        str = str.replaceAll("\\s", "").toLowerCase();

        HashMap<Character, Integer> charCount = new HashMap<>();

        for (char ch : str.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Character occurrences:");
        for (char ch : charCount.keySet()) {
            System.out.println(ch + " → " + charCount.get(ch));
        }
    }
}
