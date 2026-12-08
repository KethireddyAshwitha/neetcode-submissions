class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int high = 0;

        for(int i = 0; i < n; i++){
            high = Math.max(high, piles[i]);
        }

        int low = 1;
        int ans = 0;

        while(low <= high){

            int mid = low + (high - low)/2;
            long val = findMin(piles, mid);

            if(val <= h){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }

        }

        return ans;
    }
    public long findMin(int[] piles, long h){
        int n = piles.length;

        long val = 0;
        for(int i = 0; i < n; i++){
            
            if(piles[i] < h){
                val += 1;
            }else if((piles[i] % h) == 0){
                val += piles[i]/h;
            }else{
                val += piles[i]/h;
                val += 1;
            }
           
        }
        
        return val;
    }
}
