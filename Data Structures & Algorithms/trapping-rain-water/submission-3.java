class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int max = 0;

        int i = 0; int j = n-1;
        int maxLeft = height[0]; int maxRight = height[n-1];

        while(i <= j){
            maxLeft = Math.max(maxLeft, height[i]);
            maxRight = Math.max(maxRight, height[j]);

           if(height[i] <= height[j]){
                 max += Math.min(maxLeft, maxRight) - height[i];
                i++;
            }else{
                 max += Math.min(maxLeft, maxRight) - height[j];
                j--;
            }

           
        }

        return max;
    }
}
