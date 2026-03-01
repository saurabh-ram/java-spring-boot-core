package maps;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class IdentityHashMapDemo {

	public static void main(String[] args) {
		
		Map<String, Integer> map = new LinkedHashMap<>();
		
		map.put("Mikasa", 1);
		map.put("Eren", 2);
		map.put("Kenny", 4);
		map.put("Levi", 3);
		
		Set<String> keys = map.keySet();
		System.out.println("Keys : " + keys);
		
		Collection<Integer> values = map.values();
		System.out.println("Values : " + values);
		
		for (String key : keys) {
			System.out.println("Key: " + key + " Value: " + map.get(key));
		}
	}

}
