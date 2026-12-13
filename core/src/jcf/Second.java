package jcf;
import java.util.Stack;

public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Stack<Integer> list= new Stack<Integer>();
      list.push(40);
      list.push(20);
      list.push(30);
      
      System.out.println(list);
      System.out.println(list.peek());
      System.out.println(list);
      System.out.println(list.pop());
      System.out.println(list);
      System.out.println(list.empty());
	}

}
