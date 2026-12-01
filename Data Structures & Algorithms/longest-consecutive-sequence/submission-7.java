class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        if(n == 0 || n == 1)return n;

        for(int i  = 0; i < n; i++){
            pq.add(nums[i]);
        }

        int val = pq.peek();
        int max = 1;
        int maxLen = 1;
        
        while(!pq.isEmpty()){
            
            int num = pq.poll();
            
            if((val + 1) == num){
                max += 1;
                val = num;
            }else if(val != num){
                max = 1;
                val = num;
            }
            maxLen = Math.max(maxLen, max);
           //System.out.println(num+" "+maxLen);
        }

        return maxLen;
    }
}
