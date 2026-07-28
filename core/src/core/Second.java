package core;

public class Second {

	public static void main(String[] args) {
		
		
		areoplane one =new areoplane();
		
		
		one.pilot="abc";
		System.out.println(one.pilot);
		one.display();
		
		System.out.println(areoplane.name);
		
		areoplane two =new areoplane();
		two.pilot="xyz";
		System.out.println(two.pilot);
		two.takeoff();
		
		System.out.println(areoplane.name);
		
		
	}

}
class areoplane{
	
  static String name="air india";
	  
  String pilot;
	  
  
  public void display() {
	 System.out.println("i am in pune");

	  
	  
	  
	  
  }
  public void takeoff() {
	  System.out.println("take off");
  }
  }
  

  
