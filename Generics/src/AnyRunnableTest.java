
public class AnyRunnableTest {

	public static void main(String[] args) {
		
		AnyRunnable<Runnable> t1 = new AnyRunnable<>();
		AnyRunnable<Thread> t2 = new AnyRunnable<>();
//		AnyRunnable<String> t3 = new AnyRunnable<>();
		System.out.println("t1 and t2 : " + t1 + " and " + t2);
	}

}
