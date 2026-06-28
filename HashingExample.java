import java.util.HashMap;

public class HashingExample {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        // Insert
        map.put("Apple", 10);
        map.put("Banana", 5);
        map.put("Mango", 8);

        // Access
        System.out.println(map.get("Apple")); // 10

        // Check key
        System.out.println(map.containsKey("Banana")); // true

        // Remove
        map.remove("Mango");

        System.out.println(map);
    }
}
