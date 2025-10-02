package collection.stack;
import java.util.*;
public class TestStack {
	
	public static void main(String[] args) {
		
		Stack<String> stack=new Stack<String>();
		stack.push("A");
		stack.push("B");
		System.out.println(stack);
		String pop = stack.pop();
		System.out.println(pop);
		System.out.println(stack);
		String peek = stack.peek();
		System.out.println(peek);
		System.out.println(stack);
		
	}

}
