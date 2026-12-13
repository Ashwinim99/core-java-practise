package core;

public class Dmd {

	public static void main(String[] args) {
		
   Father father=new Son();
   father.framing();
	}

}
class Father{
	
	public void framing() {
		System.out.println("traditonal farming");
		
	}
	public void irrigation() {
		
		System.out.println("traditonal approch");
	}
}
class Son extends Father{

	public void framing() {
		System.out.println("mechanisation:tractors");
	}
	
}
