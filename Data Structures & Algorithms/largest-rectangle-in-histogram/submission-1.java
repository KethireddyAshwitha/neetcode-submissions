class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] nse = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i = n-1; i >= 0; i--){
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]){
                stack.pop();
            }

            if(stack.isEmpty()){
                nse[i] = n;
            }else{
                nse[i] = stack.peek();
            }
            stack.push(i);
        }

        int[] pse = new int[n];
        Stack<Integer> stack1  = new Stack<>();

        for(int i = 0; i < n; i++){
            while(!stack1.isEmpty() && heights[stack1.peek()] >= heights[i]){
                stack1.pop();
            }

            if(stack1.isEmpty()){
                pse[i] = -1;
            }else{
                pse[i] = stack1.peek();
            }
            stack1.push(i);
        }

        


        int max = 0;
        for(int i = 0; i < n; i++){
            int height = Math.max(heights[i], ((i - pse[i] + nse[i] - i) - 1) * heights[i]);
            max = Math.max(max, height);
        }
        return max;
    }
}
