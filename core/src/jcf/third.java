package jcf;
import java.util.List;
import java.util.HashSet;

public class third {

	public static void main(String[] args) {
		
			
				List<Integer>list=List.of(1,45,4,4,4,4,4,4,44,4,4,8,9,7);
				System.out.println(list);
				
				HashSet<Integer>hash=new HashSet<>();
				hash.addAll(list);
				 System.out.println(hash);
				 
				 System.out.println(hash.size());
				 System.out.println(hash.remove(4));
				 System.out.println(hash.contains(List.of(4,45,44)));
				 System.out.println(hash.isEmpty());
				 
				
			}

		

	}


