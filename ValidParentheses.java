
public class ValidParentheses {

    public static boolean isValid(String str) {

        char[] stack = new char[str.length()];
        int top = -1;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                top++;
                stack[top] = ch;
            }

            // Closing brackets
            else {

                if (top == -1) {
                    return false;
                }

                char pop = stack[top];
                top--;

                if (ch == ')' && pop != '(') {
                    return false;
                }

                if (ch == '}' && pop != '{') {
                    return false;
                }

                if (ch == ']' && pop != '[') {
                    return false;
                }
            }
        }

        return top == -1;
    }

    public static void main(String[] args) {

        String str = "{[()]}";

        if (isValid(str)) {
            System.out.println("Valid Parentheses");
        } else {
            System.out.println("Invalid Parentheses");
        }
    }
}
