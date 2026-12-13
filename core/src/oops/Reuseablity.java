package oops;

public class Reuseablity {

	public static void main(String[] args) {
		Honda honda=new Honda();
		honda.start();

	}

}
class car{
	public void start() {
		System.out.println("the car is starting....");
	}
	public void stop() {

          System.out.println("car is stopping...");
	}
	public void car_break() {
		System.out.println("the car has been applied the break");
	}
}
class Honda extends car{
}


	
