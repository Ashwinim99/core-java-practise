package reflectionapi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class h4 {

	
		public static void main(String[] args)throws ClassNotFoundException {
			// TODO Auto-generated method stub
			Class <?>cls=Class.forName("reflectionapi.Demo");
			
			Field[] fields=cls.getDeclaredFields();
			System.out.println(fields.length);
			
			for(int i=0;i<fields.length;i++) {
				System.out.println(fields[i]);
			}
		}

	}

class Demo{
	public int age;
	public String name;
	private String email;
}