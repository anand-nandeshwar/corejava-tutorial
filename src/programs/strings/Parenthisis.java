package programs.strings;

import java.util.Stack;

public class Parenthisis {
    public static void main(String[] args) {
        String str = "{([]))}";

        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {

            boolean result = isValid(ch, stack);
            if (!result) {
                System.out.println("Not correct parenthesis: " + ch);
                break;
            }

        }

    }

    private static boolean isValid(char ch, Stack<Character> stack) {
        if (ch == '{' || ch == '(' || ch == '[') {
            stack.push(ch);
        } else {

            if (stack.isEmpty()) {
                return false;
            }

            char top = stack.pop();

            return (top != '{' || ch == '}') && (top != '(' || ch == ')') && (top != '[' || ch == ']');
        }
        return true;
    }
}
