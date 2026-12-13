package reflectionapi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
public class h3 {

	
	public static void main(String[] args)throws ClassNotFoundException {
		// TODO Auto-generated method stub
		Class <?>cls=Class.forName("reflectionapi.A");
		
		Field[] fields=cls.getDeclaredFields();
		System.out.println(fields.length);
		
		for(int i=0;i<fields.length;i++) {
			System.out.println(fields[i]);
		}
	}

}
class A{
	public int age;
	public String name;
	private String email;
}