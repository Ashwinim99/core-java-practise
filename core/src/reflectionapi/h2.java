package reflectionapi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class h2 {

	public static void main(String[] args)throws ClassNotFoundException {
		// TODO Auto-generated method stub

		Class <?>cls=Class.forName("reflectionapi.Student");
//		Method[]methods=cls.getDeclaredMethods();
		Method[]methods=cls.getMethods();
		for(int i=0;i<methods.length;i++) {
			System.out.println(methods[i]);
		}
		
		
		
		
		
	}

}
class Student{
	
	public void run(){
		System.out.println("*");
	}
	public void display(String s) {
		System.out.println(s);
		
	}
	
	private int add( int i , int j) {
		return i+ j;
		
	}
	
}