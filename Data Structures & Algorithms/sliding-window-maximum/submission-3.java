class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n-k+1];

        int i = 0; int j = 0;
        Deque<Integer> dq = new ArrayDeque<>();

        while(i < k){
            
            while(!dq.isEmpty() && nums[i] > dq.peekLast()){
                dq.pollLast();
            }

            dq.addLast(nums[i]);

            i++;
        }

        res[0] = dq.peekFirst();

        while(i < n){
            
            if(dq.peekFirst() == nums[j]){
                dq.pollFirst();
            }

           while(!dq.isEmpty() && nums[i] > dq.peekLast()){
                dq.pollLast();
            }

            dq.addLast(nums[i]);

            j++;
            res[j] = dq.peekFirst();
            i++;
        }


        return res;
    }
}
