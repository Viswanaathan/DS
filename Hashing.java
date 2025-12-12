package Test9;
import java.util.*;

public class Hashing {
    static void addTransaction(Map<String, Integer> map, String id, int amount) {
        if (!map.containsKey(id)) {
            map.put(id, amount);
        }
        else if(map.containsKey(id))
        {
        	System.out.println("Fraud detected : "+id+" is suspicious");
        }
    }
    public static void main(String[] args) {
        Map<String, Integer> transactions = new HashMap<>();
        addTransaction(transactions, "A", 500);
        addTransaction(transactions, "B", 300);
        addTransaction(transactions, "B", 700);
        for (Map.Entry<String, Integer> entry : transactions.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
