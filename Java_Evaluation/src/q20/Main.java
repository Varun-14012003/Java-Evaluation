package q20;

class Area{
	void calcArea(int b, int h) {
		System.out.println("Area of Triangle is "+((b*h)/2));
	}
	void calcArea(int x) {
		System.out.println("Area of square is "+(x*x));
	}
}
public class Main {
	public static void main(String[] args) {
		Area a = new Area();
		a.calcArea(10);
		a.calcArea(12, 5);
	}
}
