import java.util.ArrayList;

public class WildcardParams {

	public static void main(String[] args) {
		WildcardParams wcp = new WildcardParams();
//		wcp.myMethod(new ArrayList<String>());
		wcp.myMethod(new ArrayList<Thread>());
		wcp.myMethod(new ArrayList<Runnable>());
		wcp.myMethod(new ArrayList<MyClass>());
		wcp.myMethod(new ArrayList<AnyRunnable<Runnable>>());
		wcp.method1(new ArrayList<A>());
		wcp.method1(new ArrayList<B>());
		wcp.method2(new ArrayList<A>());
//		wcp.method2(new ArrayList<B>());
	}
	
	public void myMethod(ArrayList<? extends Runnable> l) {
		l.add(null);
//		l.add("str");
	}
	
	public void method1(ArrayList<? super B> l) {
		l.add(null);
//		l.add(new A());
		l.add(new B());
	}
	
	public void method2(ArrayList<? super A> l) {
		l.add(null);
		l.add(new A());
		l.add(new B());
	}

}
