package Test2;
import java.util.*;

public class Strings {
    public static void main(String[] args) {
        Set<String> dictionary = new HashSet<>();
        dictionary.add("Apple");
        dictionary.add("App");
        dictionary.add("Answer");
        dictionary.add("Ant");
        dictionary.add("But");
        dictionary.add("Butter");
        dictionary.add("Butcher");
        dictionary.add("Butler");
        dictionary.add("Cat");
        dictionary.add("Capture");
        dictionary.add("Captain");
        dictionary.add("Car");
        dictionary.add("Dog");
        dictionary.add("Door");
        dictionary.add("Doctor");
        dictionary.add("Next");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter prefix (like Ap, Do, Bu): ");
        String input = sc.nextLine().trim();
        ArrayList<String> matches = new ArrayList<>();
        for (String word : dictionary) {
            if (word.startsWith(input)) {
                matches.add(word);
            }
        }
        if (matches.isEmpty()) {
            System.out.println("No suggestions found for: " + input);
        } else {
            Collections.sort(matches);
            System.out.println("Suggestions: " + matches);
        }
    }
}
