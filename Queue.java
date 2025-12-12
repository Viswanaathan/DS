package Test6;
import java.util.*;
public class Queue {
    public static void main(String[] args) {
        java.util.Queue<String> queue = new LinkedList<>();
        queue.add("Alice, 10:00, Priority 5");
        queue.add("Bob, 10:15, Priority 9");
        queue.add("Charlie, 10:30, Priority 3");
        queue.add("David, 10:45, Priority 10");
        List<String> list = new ArrayList<>(queue);
        Collections.sort(list, (a, b) -> {
            int pa = Integer.parseInt(a.split("Priority ")[1]);
            int pb = Integer.parseInt(b.split("Priority ")[1]);
            return Integer.compare(pb, pa);
        });
        for (String patient : list)
            System.out.println("Sending: " + patient);
    }
}
