class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Stack<Integer> stack = new Stack<>();
        int totalValue = 0;

        for(int i = 0; i < n; i++){
            String ch = tokens[i];

            
            if(!ch.equals("+") && !ch.equals("*") && !ch.equals("-") && !ch.equals("/")){
                System.out.println(i);
                int val = Integer.parseInt(ch);
                stack.push(val);
                continue;
            }

            int secondVal = stack.pop();
            int firstVal = stack.pop();
            

            if(ch.equals("+")){
                int sum = firstVal + secondVal;
                totalValue = sum;
            }else if(ch.equals("-")){
                int sub = firstVal - secondVal;
                totalValue = sub;
            }else if(ch.equals("*")){
                int mul = firstVal * secondVal;
                totalValue = mul;
            }else{
                int div = firstVal / secondVal;
                totalValue = div;
            }

            stack.push(totalValue);
        }
        return stack.peek();
    }
   
}
