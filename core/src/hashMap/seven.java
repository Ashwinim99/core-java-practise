package hashMap;
import java.util.HashMap;


public class seven {

	public static void main(String[] args) {
		 String  s="HELLO USS TEAM";
		    
		    
		     
		     char[]chars=s.toCharArray();
		     HashMap<Character,Integer>mp=new HashMap<Character,Integer>();
		     
		     for(int i=0;i<chars.length;i++) {
		    	 if(chars[i]=='a'||chars[i]=='e'||chars[i]=='i'||chars[i]=='o'||chars[i]=='u') {
		    	 if(mp.containsKey(chars[i])) {
		    		 int freq=mp.get(chars[i])+1;
		    		 mp.put(chars[i], freq);
		    		 
		    	 }
		    	 else {
		    		 mp.put(chars[i], 1);
		    	 } 
		    	 }
		     }
		     System.out.println(mp);
			

		     }
	}



	


