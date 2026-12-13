package core;

public class Palinsrome3 {

	public static void main(String[] args) {
		String s="ashu";
		String  s1="";
		
		for(int i=s.length()-1;i>=1;i--) {
			s1=s1+s.charAt(i);}
		
			if(s.equals(s1)) {
				System.out.println("yes");
			}
			else {
				System.out.println("not");
			}
			
		
		}
		}


