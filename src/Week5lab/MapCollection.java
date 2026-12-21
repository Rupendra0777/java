package Week5lab;

import java.util.HashMap;
import java.util.Map;

public class MapCollection {
	public static void main(String[] args) {
		Map<String, String> phoneNumbers = new HashMap<>();
		phoneNumbers.put("Alice", "555-1234");
		phoneNumbers.put("Robert", "555-6789");
		System.out.println(phoneNumbers.get("Alice")); // "555-1234" (String)
		System.out.println(phoneNumbers.size()); // 2 (int)
		System.out.println(phoneNumbers.isEmpty()); // false (boolean)
		System.out.println(phoneNumbers.containsKey("Alice")); // true (boolean)
		System.out.println(phoneNumbers.containsKey("Simon")); // false (boolean)
		System.out.println(phoneNumbers.containsValue("555-1234")); // true (boolean)
		phoneNumbers.put("Alice", "555-4321");
		System.out.println(phoneNumbers.toString()); // "{Robert=555-6789, Alice=555-4321}" (String)
	}
}
