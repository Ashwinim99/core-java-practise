package core;

public class Thiskeyword {

	public static void main(String[] args) {
	
		Student s1=new Student(90);
//		System.out.println(s1.age);
		s1.display();

	}
}
class Student {
	int age;
	
	Student(int age){
		this.age=age;
	}
	void display() {
		System.out.println(this.age);
	}
}
