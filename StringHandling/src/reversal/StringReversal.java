package reversal;

public class StringReversal {

	public String firstWay(String actual) {
		String reversed = "";
		for (int i = actual.length(); i > 0; i--) {
			reversed += actual.charAt(i-1);
		}
		return reversed;
	}
	
	public String secondWay(String actual) {
		byte[] s1 = actual.getBytes();
		byte[] s2 = new byte[s1.length];
		float[] arr = new float['h'];
		System.out.println("arr size : " + arr.length);
		
		for (int i = 0; i < s1.length; i++) {
			s2[i] = s1[s1.length-i-1];
		}
		
		String reversed = new String(s2);
		return reversed;
	}
	
	public static void main(String[] args) {
		String str = "Gojo Satoru";
		StringReversal sr = new StringReversal();
		System.out.println("first: " + sr.firstWay(str));
		System.out.println("second: " + sr.secondWay(str));
	}

}
