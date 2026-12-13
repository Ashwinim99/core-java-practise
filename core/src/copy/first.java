package copy;

public class first {

	public static void main(String[] args) throws CloneNotSupportedException {
		//shallo copy example
		Address add=new Address("pune", "maharastra", "411401", "shinhgad", "8888888");
        student s=new student(10,"ashu",add);
   System.out.println("s name:"+s.name);
   System.out.println("s pincode"+s.add.pincode);
   student s2=(student)s.clone();
   System.out.println("---------");
   
   System.out.println("s2 name:"+s2.name);
   System.out.println("s2 pincode"+s2.add.pincode);
   
   System.out.println("________");
   
   System.out.println("chaning name of student two:");
   s2.name="nandini";

   System.out.println("s name:"+s.name);
   System.out.println("s2 name:"+s2.name);
   
   System.out.println("chaning pincode of student two:");
   s2.add.pincode="00000";
   System.out.println("s name:"+s.add.pincode);
   System.out.println("s2 name:"+s2.add.pincode);
   
   
	}

}
class student implements Cloneable{
	int id;
	String name;
	Address add;
	
	

	public student(int id, String name, Address add) {
		super();
		this.id = id;
		this.name = name;
		this.add = add;
		
	}
	public Object clone() throws CloneNotSupportedException {
		 //after add this 3 lines its ex of deep copy
		 student s3=(student)super.clone();
		 s3.add=(Address)this.add.clone();
		 return s3;
		 //return super.clone();
		 
		 
		 
	 }
}
class Address implements Cloneable{
	String city;
	String state;
	String pincode;
	String locality;
	String moblie;
	public Address(String city, String state, String pincode, String locality, String moblie) {
		super();
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.locality = locality;
		this.moblie = moblie;
	}
	public Object clone() throws CloneNotSupportedException {
		 return super.clone();
	 }
	
	
}
