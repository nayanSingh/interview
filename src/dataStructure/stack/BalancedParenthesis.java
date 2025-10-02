package dataStructure.stack;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;

//Balanced Parenthesis
//
//String testcase1 = {}[]() //true
//String testcase1 = {()} //true
//String testcase1 = {}[) //false
public class BalancedParenthesis {

	public static void main(String[] args) {
		// String testcase = "{}[]()"; //true
		// String testcase = "{()}"; // true
		// String testcase = "{}[)"; // false
		// String testcase = "{(([])[])[]]}";//false
		String testcase = "}][}}(}][))]";
		System.out.println(bailancedString1(testcase));

	}

	private static boolean bailancedString1(String str) {
		List<String> list = Arrays.asList(str.split(""));
		Stack<String> stack = new Stack<String>();
		for (String s : list) {
			if (stack.size() == 0 && (s.equals("}") || s.equals(")") || s.equals("]"))) {
				return false;
			}
			if (s.equals("{") || s.equals("}")) {
				if (s.equals("{")) {
					stack.add(s);
				} else {
					String value = stack.peek();
					if (value.equals("{")) {
						stack.pop();
					} else {
						return false;// For case 4 input
					}
				}
			} else if (s.equals("(") || s.equals(")")) {
				if (s.equals("(")) {
					stack.add(s);
				} else {
					String value = stack.peek();
					if (value.equals("(")) {
						stack.pop();
					} else {
						return false;
					}
				}

			} else {

				if (s.equals("[")) {
					stack.add(s);
				} else {
					String value = stack.peek();
					if (value.equals("[")) {
						stack.pop();
					} else {
						return false;
					}
				}

			}
		}

		return stack.size() == 0 ? true : false;
	}

}
