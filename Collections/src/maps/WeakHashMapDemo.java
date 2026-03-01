package maps;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {

	public static void main(String[] args) throws InterruptedException {
		
		Map<User, String> map = new HashMap<>();
		Map<User, String> mapW1 = new WeakHashMap<>();
		Map<User, String> mapW2 = new WeakHashMap<>();
		
		User u1 = new User();
		User u2 = new User();
		map.put(u1, "Tom");
		mapW1.put(u1, "Tom");
		mapW1.put(u2, "Tom");
		mapW2.put(u2, "Tom");
		
		System.out.println("map: " + map);
		System.out.println("mapW1: " + mapW1);
		System.out.println("mapW2: " + mapW2);
		
		u1 = null;
		u2 = null;
		
		System.gc();
		Thread.sleep(5000);
		
		System.out.println("map: " + map);
		System.out.println("mapW1: " + mapW1);
		System.out.println("mapW2: " + mapW2);
		
	}

}
