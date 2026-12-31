package reflectionapi;

import java.lang.reflect.Constructor;

public class h1 {

	public static void main(String[] args) throws ClassNotFoundException
	{
		
		Class <?>cls=Class.forName("reflectionapi.Employee");
		Constructor<?>[]constructor=cls.getDeclaredConstructors();
          
		for(int i=0;i<constructor.length;i++) {
			System.out.println(constructor[i]);
			
			
			
		}
		System.out.println(constructor.length);
		System.out.println("*&&**");
		
		
		
		//total 19  constructor ;and 2 are private and all is public
		Class <?>cls2=Class.forName("java.lang.String");
		Constructor<?>[]constructor2=cls2.getDeclaredConstructors();
		System.out.println(constructor2.length);
		
		for(int i=0;i<constructor2.length;i++) {
			System.out.println(constructor2[i]);
		}
	}

}
class Employee{
	
	public Employee(){
	
}
	public Employee(int i) {
		
	}
	private Employee (int i,int j) {
		
	}
}

