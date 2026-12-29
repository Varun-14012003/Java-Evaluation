package q9_2;
import q9_1.*;
class D {
	public static void main(String[] args) {
		A ob = new A();
		//System.out.println(ob.a);
		//System.out.println(ob.b);
		System.out.println(ob.c);
		//System.out.println(ob.d);
	}
}

class E extends A{
	public static void main(String[] args) {
		E ob = new E();
		//System.out.println(ob.a);
		//System.out.println(ob.b);
		System.out.println(ob.c);
		System.out.println(ob.d);
	}
}