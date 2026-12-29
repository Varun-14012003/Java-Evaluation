package q4;

class InvalidOperationException extends Exception{
	public InvalidOperationException() {
		// TODO Auto-generated constructor stub
		System.out.println("Invalid Operation");
	}
}
public class Main {
	public static void calculator(int a, int b, String operation) throws InvalidOperationException {
		if(operation == "+") {
			System.out.println(a+b);
		} else if(operation == "-") {
			System.out.println(a-b);
		} else if(operation == "*") {
			System.out.println(a*b);
		} else if(operation == "/") {
			try {
				System.out.println(a/b);
			} catch (ArithmeticException e) {
				// TODO: handle exception
				System.out.println(e);
			}
		}else {
			throw new InvalidOperationException();
		}
	}

	public static void main(String[] args) {
		try {
			calculator(10, 20, "%");
		} catch (InvalidOperationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
