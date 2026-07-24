package core;

public class First {

	public static void main(String[] args) {
	 
		Java_uss first=new Java_uss();
		
		first.name="ashwini";
		first.age=22;
		first.gender='F';
		first.laptop="ASUS";
		
		
       Java_uss second=new Java_uss();
		
		second.name="nandini";
		second.age=22;
		second.gender='F';
		second.laptop="ASUS";
        
		
		
		System.out.println("teacher:"+first.teacher);
		System.out.println(first.name);
		System.out.println(first.laptop);
		first.study();
		first.teacher="mahi";
		
		
		System.out.println("teacher:"+second.teacher);
		System.out.println(second.name);
		System.out.println(second.laptop);
		second.Sleep();
		
		 Java_uss third=new Java_uss();
			
		 third.name="shivani";
		 third.age=21;
		 third.gender='F';
		 third.laptop="ASUS";
			System.out.println("teacher:"+third.teacher);
			System.out.println(third.name);
			System.out.println(third.laptop);
			third.travel();
			
		
	}

}
class Java_uss{
	 static String teacher="Mahesh";
	 
	 String name;
	 int age;
	 char gender;
	 String laptop;
	 
	 public void study() {
		 String s="AC";
		 System.out.println("i am studying .....in "+s);
	 }
	 public void Sleep(){
		 System.out.println("i am sleeping ");
	 }
	 public void  travel(){
		 System.out.println(" i am travlling");
	 }
}

