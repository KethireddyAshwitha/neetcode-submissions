class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;

        if(n == 1 || n == 0)return n;

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < n; i++){
            set.add(nums[i]);
        }

        int maxLen = 1;

        for(int num : set){

            if(!set.contains(num - 1)){
                int val = num+1;
                int cnt = 1;
                
                while(set.contains(val)){
                    val += 1;
                    cnt += 1;
                }

                maxLen = Math.max(maxLen, cnt);
            }
        }

        return maxLen;
    }
}
