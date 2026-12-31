package reflectionapi;
import java.lang.reflect.Constructor;
public class h7 {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException {
		// TODO Auto-generated method stub

		
		Class<?>cls=Class.forName("reflectionapi.Employee1");
		Constructor<?>cons=cls.getDeclaredConstructor(null);
		System.out.println(cons);
	}

}
class Employee1{
	private void Employee(){
		System.out.println("*****");
	}
}
