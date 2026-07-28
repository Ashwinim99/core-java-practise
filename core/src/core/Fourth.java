package core;

public class Fourth {

	public static void main(String[] args) {
City c1=new City();
		
		
		int []s=c1.display();
		System.out.println(s[0]);
	    int []arr=c1.display();

	}
}

class City {
	String name;
	
		public static  int [] display()
		{
		   int  []arr=new int [] {12,10,23};
			return arr;
		}
	}


	