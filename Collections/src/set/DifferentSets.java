package set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.TreeSet;

public class DifferentSets {
	
	public static void main(String[] args) {
		Random obj = new Random();
		HashSet<Integer> set1 = new HashSet<>();
		LinkedHashSet<Integer> set2 = new LinkedHashSet<>();
		TreeSet<Integer> set3 = new TreeSet<>();
		for (int i = 0; i < 5; i++) {
			int x = obj.nextInt(100);
			System.out.println("x : " + x);
			set1.add(x);
			set2.add(x);
			set3.add(x);
		}
		System.out.println("set1 : " + set1);
		System.out.println("set2 : " + set2);
		System.out.println("set3 : " + set3);
	}
}
