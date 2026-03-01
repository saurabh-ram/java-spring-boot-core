package collectionutil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortedList {

	public static void main(String[] args) {
		
		List<String> l = new ArrayList<>();
		
		l.add("A");
		l.add("C");
		l.add("X");
		l.add("S");
		l.add("R");
		l.add("Z");
		
		System.out.println("Before sorting: " + l);
		
		Collections.sort(l);
		
		System.out.println("After sorting: " + l);
		
		int result = Collections.binarySearch(l, "X");
		System.out.println("Index is: " + result);
		
		String str1 = "B";
		int indexOfStr1 = Collections.binarySearch(l, str1);
		System.out.println(str1 + " can be inserted at " + indexOfStr1);
		
		String str2 = "D";
		int indexOfStr2 = Collections.binarySearch(l, str2);
		System.out.println(str2 + " can be inserted at " + indexOfStr2);
		
		String[] s = {"A", "C", "X", "Z"};
		System.out.println(Arrays.toString(s));
		List<String> lst = Arrays.asList(s);
		lst.set(1, "B");
		System.out.println(lst);
//		lst.add("O");
		
	}

}
