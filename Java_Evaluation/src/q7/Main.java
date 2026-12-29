package q7;

class Animals{
	public void hasEyes(){
		System.out.println("Animals have 2 eyes");
	}
}
class Dogs extends Animals{
	public void hasLegs() {
		System.out.println("Dogs have 4 legs");
	}
}
class Fish extends Animals{
	public void hasScales() {
		System.out.println("Fishes have scales");
	}		
}
class Jellyfish extends Fish{
	public void hasNoBones() {
		System.out.println("JellyFish has no bone");
	}
}
public class Main {
	public static void main(String[] args) {
		Jellyfish j = new Jellyfish();
		j.hasNoBones(); 
		j.hasScales(); //single level
		j.hasEyes();  //multi level
	}
}
