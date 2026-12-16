import java.util.Deque;
import java.util.ArrayDeque;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		
		Main res = new Main();
		String s="{(})";
		
		System.out.println(res.isValid(s));
		
	}
	
	

public boolean isValid(String s) {
    Deque<Character> stack = new ArrayDeque<>();

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if (c == '(' || c == '[' || c == '{') {
            stack.push(c);
        }
        else if (stack.isEmpty()) {
            return false;
        }
        else if (c == ')') {
            if (stack.peek() == '(') {
                stack.pop();
            } else {
                return false;
            }
        }
        else if (c == ']') {
            if (stack.peek() == '[') {
                stack.pop();
            } else {
                return false;
            }
        }
        else if (c == '}') {
            if (stack.peek() == '{') {
                stack.pop();
            } else {
                return false;
            }
        }
        else {
            return false;
        }
    }

    return stack.isEmpty();
}
}
