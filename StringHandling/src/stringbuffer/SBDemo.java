package stringbuffer;

public class SBDemo {

	public static void main(String[] args) {
		
		String s1 = new String("sau");
		String s2 = "sau";
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		StringBuffer s3 = new StringBuffer("sau");
		StringBuffer s5 = new StringBuffer("sau");
		StringBuilder s4 = new StringBuilder("sau");
		StringBuilder s6 = new StringBuilder("sau");
//		System.out.println(s1.equals(s3));
//		System.out.println(s1.equals(s4));
//		System.out.println(s3.equals(s4));
		System.out.println("equals()");
		System.out.println(s3.equals(s5));
		System.out.println(s4.equals(s6));
		System.out.println("==");
		System.out.println(s3==s5);
		System.out.println(s4==s6);
		
	}

}
