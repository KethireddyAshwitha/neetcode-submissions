class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length; int m = matrix[0].length;

        int i = 0;
        int low = 0; int high = m-1;

        while(i < n){

            if(matrix[i][low] <= target && matrix[i][high] >= target){
                boolean flag = isTargetExist(matrix[i], target);
                if(flag)return true;
            }

            i++;
        }

        return false;
    }
    public boolean isTargetExist(int[] nums, int target){
        int n = nums.length;
        int low = 0; int high = n-1;

        while(low <= high){

            int mid = low + (high - low)/2;

            if(nums[mid] == target)return true;
            else if(nums[mid] < target)low = mid + 1;
            else high = mid - 1;
        }

        return false;
    }
}
