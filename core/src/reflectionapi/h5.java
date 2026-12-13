package reflectionapi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public class h5 {

	public static void main(String[] args)throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		// TODO Auto-generated method stub

		
		Class <?>cls=Class.forName("reflectionapi.library");
		Constructor<?>cons=cls.getDeclaredConstructor(int.class,String.class);
				
				cons.trySetAccessible();
		Object obj=cons.newInstance(123,"ashwini");
		
		
		Method m=cls.getDeclaredMethod("display",String.class);
		m.trySetAccessible();
		m.invoke(obj, "nanded");
		Field f=cls.getDeclaredField("district");
		f.trySetAccessible();
		System.out.println(f.get(obj));
	
		m.invoke(obj, "amravati");
		System.out.println(f.get(obj));
	


}
class library{
	private String district="nagpur";
	
	private library(int i ,String s) {
		
		System.out.println("****");
		System.out.println(i+s.length());
	}
	private void display(String city) {
		System.out.println("welcome to :"+city);
	}
}
}
