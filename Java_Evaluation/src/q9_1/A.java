package q9_1;

public class A {
	int a = 10;
	private int b = 20;
	public int c = 30;
	protected int d = 40;
}

class B{
	public static void main(String[] args) {
		A ob = new A();
		System.out.println(ob.a);
		//System.out.println(ob.b);
		System.out.println(ob.c);
		System.out.println(ob.d);
	}
}

class C extends A{
	public static void main(String[] args) {
		C ob = new C();
		System.out.println(ob.a);
		//System.out.println(ob.b);
		System.out.println(ob.c);
		System.out.println(ob.d);
	}
}
