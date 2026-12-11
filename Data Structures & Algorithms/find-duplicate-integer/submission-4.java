class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
       
        int slow = 0; int fast = 0;
        int prevSlow = 0; int prevFast = 0;

        while(fast < n){

            
            slow = nums[slow];
            fast = nums[nums[fast]];

            if(slow  == fast){
               int slow2 = 0;
               while(slow != slow2){
                    slow = nums[slow];
                    slow2 = nums[slow2];
               }
               return slow;
            }

        }

        return -1;
    }
}
