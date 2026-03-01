package maps;

import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
		
		Map<String, String> mapI = new IdentityHashMap<>();
		Map<String, String> mapL = new LinkedHashMap<>();
		Map<String, String> map = new HashMap<>();
		Map<String, String> mapW = new WeakHashMap<>();
		
		String hashira1 = new String("Hashira");
		String hashira2 = new String("Hashira");
		String hashira3 = new String("Hashira");
		
		mapI.put(hashira1, "Tanjiro");
		mapI.put(hashira2, "Zenitsu");
		mapI.put(hashira3, "Inosuke");
		mapL.put(hashira1, "Tanjiro");
		mapL.put(hashira2, "Zenitsu");
		mapL.put(hashira3, "Inosuke");
		map.put(hashira1, "Tanjiro");
		map.put(hashira2, "Zenitsu");
		map.put(hashira3, "Inosuke");
		mapW.put(hashira1, "Tanjiro");
		mapW.put(hashira2, "Zenitsu");
		mapW.put(hashira3, "Inosuke");
		
		Set<String> keysOfI = mapI.keySet();
		System.out.println("Keys of IdentityHashMap: " + keysOfI);
		Set<String> keysOfL = mapL.keySet();
		System.out.println("Keys of LinkedHashMap: " + keysOfL);
		Set<String> keys = map.keySet();
		System.out.println("Keys : " + keys);
		Set<String> keysOfW = mapW.keySet();
		System.out.println("Keys of WeakHashMap: " + keysOfW);
		
		Collection<String> valuesOfI = mapI.values();
		System.out.println("Values of IdentityHashMap: " + valuesOfI);
		Collection<String> valuesOfL = mapL.values();
		System.out.println("Values of LinkedHashMap: " + valuesOfL);
		Collection<String> values = map.values();
		System.out.println("Values : " + values);
		Collection<String> valuesOfW = mapW.values();
		System.out.println("Values of WeakHashMap: " + valuesOfW);
		
		for (String key : keysOfI) {
			System.out.println("IdentityHashMap -> Key: " + key + " Value: " + mapI.get(key));
		}
		
		for (String key : keysOfL) {
			System.out.println("LinkedHashMap -> Key: " + key + " Value: " + mapL.get(key));
		}
		
		for (String key : keys) {
			System.out.println("HashMap -> Key: " + key + " Value: " + map.get(key));
		}
		
		for (String key : keysOfW) {
			System.out.println("WeakHashMap -> Key: " + key + " Value: " + mapW.get(key));
		}
	}

}
