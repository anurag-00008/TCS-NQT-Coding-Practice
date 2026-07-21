import java.util.Scanner;
import java.util.LinkedHashMap;
import java.util.Map;

public class CCF {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        LinkedHashMap<Character, Integer> frequency =
                new LinkedHashMap<Character, Integer>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (frequency.containsKey(ch)) {
                frequency.put(ch, frequency.get(ch) + 1);
            }
            else {
                frequency.put(ch, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {

            System.out.print(entry.getKey() + "=" +
                             entry.getValue() + " ");
        }
    }
}