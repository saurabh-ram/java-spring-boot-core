package navigable;

import java.util.TreeSet;

public class NavigableTreeSet {

	public static void main(String[] args) {
		
		TreeSet<Integer> s = new TreeSet<>();
		System.out.println(s.pollFirst());
		System.out.println(s.pollLast());
		System.out.println(s.ceiling(20));
		System.out.println(s.higher(20));
		System.out.println(s.floor(40));
		System.out.println(s.lower(40));
		
		s.add(10);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(50);
		
		System.out.println(s);
		
		System.out.println(s.ceiling(20));
		System.out.println(s.higher(20));
		System.out.println(s.higher(50));
		System.out.println(s.floor(40));
		System.out.println(s.lower(40));
		System.out.println(s.lower(10));
		System.out.println(s.pollFirst());
		System.out.println(s.pollLast());
		System.out.println(s.descendingSet());
		System.out.println(s);
	}

}
