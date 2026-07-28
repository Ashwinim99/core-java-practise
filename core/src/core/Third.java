package core;

public class Third {

	public static void main(String[] args) {
	
		village city = new village();
	
	int []s=city.display();
	System.out.println(s[0]);
	int [] arr=city.display();
	
		
		
	}

}
class village{

	public int [] display() {
	
		int []arr =new int []{12,10,23};
		return arr;
		
	}
}



