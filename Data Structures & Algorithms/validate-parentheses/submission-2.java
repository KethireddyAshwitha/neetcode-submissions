class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int n = s.length();

        if(n == 1 || n % 2 != 0)return false;

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
                continue;
            }

            if(stack.isEmpty())return false;

            if(ch == '}'){
                char peekElement = stack.pop();
                if(peekElement != '{')return false;
            }else if(ch == ']'){
                char peekElement = stack.pop();
                if(peekElement != '[')return false;
            }else{
                char peekElement = stack.pop();
                if(peekElement != '(')return false;
            }
        }

        if(!stack.isEmpty())return false;
        return true;

    }
}
