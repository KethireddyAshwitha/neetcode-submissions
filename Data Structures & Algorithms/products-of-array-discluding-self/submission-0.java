class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];

       int total = 1;
       int cnt = 0;
      
        for(int i = 0; i < n; i++){
            if(nums[i] == 0){
                cnt++;
            }else{
                 total *= nums[i];
            }
        }

        if(cnt > 1){
            Arrays.fill(arr, 0);
            return arr;
        }

        for(int i = 0; i < n; i++){
           
           if(cnt == 0){
            arr[i] = total / nums[i];
           }else{
            if(nums[i] == 0){
                arr[i] = total;
            }else{
                arr[i] = 0;
            }
           }

        }

        return arr;
    }
}  
