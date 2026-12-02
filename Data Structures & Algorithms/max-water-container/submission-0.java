class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int i = 0; int j = n-1;
        int maxWater = 0;

        while(i <= j){  

            maxWater = Math.max(maxWater, Math.min(heights[i], heights[j]) * (j-i));

            if(heights[i] < heights[j]){
                i++;
            }else{
                j--;
            }

        }


        return maxWater;

    }
}
