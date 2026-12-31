package reflectionapi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public class h6 {

	
	public static void main(String[] args)throws ClassNotFoundException,NoSuchMethodException,SecurityException,NoSuchFieldException, IllegalAccessException, InvocationTargetException{
			
			
           
			Class<?> cls=Class.forName("reflectionapi.Aeroplane");
			
			Method m=cls.getDeclaredMethod("run");
			m.trySetAccessible();
			m.invoke(null);
			
			Field f=cls.getDeclaredField("name");
			f.trySetAccessible();
			System.out.println(f.get(null));
			f.set(null,"Axima");
			
			System.out.println(f.get(null));
				}
         }
	class Aeroplane{
		
		private static String name="boaing777";
	 
		private static void run() {
			System.out.println("the static run method");
		}
	}