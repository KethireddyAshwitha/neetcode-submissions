class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int i = 0;
        int j = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0;
        int maxLen = 0;
        
        while(i < n){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
            max = Math.max(max, map.get(ch));

            while((i - j + 1) - max  > k){
                char ch1 = s.charAt(j);
                map.put(ch1, map.get(ch1) - 1);
                j++;
            } 

            maxLen = Math.max(maxLen, (i - j + 1));
            i++;
        }

        return maxLen;
    }
}
