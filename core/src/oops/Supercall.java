package oops;


public class Supercall {

	public static void main(String[] args) {
		
		Student2 stud=new Student2();
		
		stud.display();
		}

	}
class Student1 {
		public void Study(){
			System.out.println("student is studying");
			
		}
	}
	class Student2 extends Student1 {
	public void display()
	{
	super.Study();
		System.out.println("display method");
	}
	
		
	}


