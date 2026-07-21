import java.util.Scanner;
import java.util.HashMap;

public class NRC {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        HashMap<Character, Integer> frequency =
                new HashMap<Character, Integer>();

        // Count frequency of every character
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        // Find first non-repeating character
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (frequency.get(ch) == 1) {

                System.out.println(ch);
                return;
            }
        }

        System.out.println("No Non-Repeating Character");
    }
}
