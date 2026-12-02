class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(n == 0 || n == 1)return n;
        int longest = 0;

        HashMap<Character,Integer> map = new HashMap<>();
        int j = 0;

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                j = Math.max(j, map.get(ch));
            }
           // System.out.println(i+" "+j);
            longest = Math.max(longest, i - j + 1);
            map.put(ch, i+1);
        }

       
        return longest;
    }
}
