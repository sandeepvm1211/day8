package day8;
import java.util.Stack;
public class demo13 {
	public static void main(String[]args) {
		Stack<Integer> stack=new Stack<>();
		stack.push(10);
		stack.push(5);
		int b=stack.pop();
		int a=stack.pop();
		stack.push(a-b);
		System.out.println("Result="+stack.pop());
	}
}